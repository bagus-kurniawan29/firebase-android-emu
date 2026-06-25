package com.xynra.firebase
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "kampus.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val query = """
            CREATE TABLE mahasiswa(
               id INTEGER PRIMARY KEY AUTOINCREMENT,
               nama TEXT,
               nim TEXT
            )
        """.trimIndent()

        db.execSQL(query)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS mahasiswa")
        onCreate(db)
    }

    fun insertData(nama: String, nim: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()

        values.put("nama", nama)
        values.put("nim", nim)

        val result = db.insert("mahasiswa", null, values)
        return result != -1L
    }

    fun tampilData(): String {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM mahasiswa", null)

        var data = ""

        while (cursor.moveToNext()) {
            val nama = cursor.getString(1)
            val nim = cursor.getString(2)

            data += "Nama : $nama\n"
            data += "NIM : $nim\n\n"
        }

        cursor.close()
        return data
    }
}