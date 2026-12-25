package com.abir.runtrack.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import org.json.JSONArray

/** Local-only SQLite store. No run, goal or route data leaves this device. */
class RunDatabase(context: Context) : SQLiteOpenHelper(context, "runtrack_local.db", null, 1) {
    data class RunRecord(
        val id: Long,
        val startedAt: Long,
        val durationSeconds: Long,
        val distanceMeters: Double,
        val averagePaceSecondsPerKm: Double,
        val route: List<Pair<Double, Double>>
    )

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """CREATE TABLE runs (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                started_at INTEGER NOT NULL,
                duration_seconds INTEGER NOT NULL,
                distance_meters REAL NOT NULL,
                avg_pace_seconds REAL NOT NULL,
                route_json TEXT NOT NULL
            )""".trimIndent()
        )
        db.execSQL("CREATE INDEX runs_started_at_idx ON runs(started_at)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) = Unit

    fun addRun(startedAt: Long, durationSeconds: Long, distanceMeters: Double, route: List<Pair<Double, Double>>): Long {
        val pace = if (distanceMeters > 0.0) durationSeconds / (distanceMeters / 1000.0) else 0.0
        val routeJson = JSONArray().apply {
            route.forEach { (lat, lon) -> put(JSONArray().put(lat).put(lon)) }
        }.toString()
        val values = ContentValues().apply {
            put("started_at", startedAt)
            put("duration_seconds", durationSeconds)
            put("distance_meters", distanceMeters)
            put("avg_pace_seconds", pace)
            put("route_json", routeJson)
        }
        return writableDatabase.insert("runs", null, values)
    }

    fun allRuns(): List<RunRecord> {
        val result = mutableListOf<RunRecord>()
        readableDatabase.query("runs", null, null, null, null, null, "started_at DESC").use { c ->
            while (c.moveToNext()) {
                val coords = mutableListOf<Pair<Double, Double>>()
                val json = JSONArray(c.getString(c.getColumnIndexOrThrow("route_json")))
                for (i in 0 until json.length()) {
                    val item = json.getJSONArray(i)
                    coords += item.getDouble(0) to item.getDouble(1)
                }
                result += RunRecord(
                    c.getLong(c.getColumnIndexOrThrow("id")),
                    c.getLong(c.getColumnIndexOrThrow("started_at")),
                    c.getLong(c.getColumnIndexOrThrow("duration_seconds")),
                    c.getDouble(c.getColumnIndexOrThrow("distance_meters")),
                    c.getDouble(c.getColumnIndexOrThrow("avg_pace_seconds")),
                    coords
                )
            }
        }
        return result
    }

    fun totalDistanceSince(sinceMillis: Long): Double {
        return readableDatabase.rawQuery(
            "SELECT COALESCE(SUM(distance_meters),0) FROM runs WHERE started_at >= ?",
            arrayOf(sinceMillis.toString())
        ).use { c -> if (c.moveToFirst()) c.getDouble(0) else 0.0 }
    }

    fun lastRunAt(): Long = readableDatabase.rawQuery("SELECT COALESCE(MAX(started_at),0) FROM runs", null)
        .use { c -> if (c.moveToFirst()) c.getLong(0) else 0L }

    fun deleteAllRuns() { writableDatabase.delete("runs", null, null) }
}

object RunFormat {
    fun duration(seconds: Long): String {
        val h = seconds / 3600
        val m = (seconds % 3600) / 60
        val s = seconds % 60
        return if (h > 0) "%02d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
    }

    fun pace(distanceMeters: Double, durationSeconds: Long): String {
        if (distanceMeters < 20.0) return "—"
        val sec = (durationSeconds / (distanceMeters / 1000.0)).toInt().coerceAtLeast(0)
        return "%d:%02d".format(sec / 60, sec % 60)
    }

    fun paceFromSpeed(speedMetersPerSecond: Double): String {
        if (speedMetersPerSecond <= 0.5) return "—"
        val seconds = (1000.0 / speedMetersPerSecond).toInt().coerceAtLeast(0)
        return "%d:%02d".format(seconds / 60, seconds % 60)
    }

    fun km(meters: Double): String = "%.2f".format(meters / 1000.0)
}
