package com.example.controlmedidores.datos

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.controlmedidores.modelo.RegistroMedicion
import com.example.controlmedidores.modelo.TipoMedidor

class BaseDatosMedidores(contexto: Context) : SQLiteOpenHelper(
    contexto.applicationContext,
    NOMBRE_BD,
    null,
    VERSION_BD
) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLA_MEDICIONES (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_TIPO TEXT NOT NULL,
                $COL_LECTURA REAL NOT NULL,
                $COL_FECHA TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLA_MEDICIONES")
        onCreate(db)
    }

    fun insertarMedicion(
        tipoMedidor: TipoMedidor,
        lectura: Double,
        fechaLectura: String
    ): Long {
        val valores = ContentValues().apply {
            put(COL_TIPO, tipoMedidor.name)
            put(COL_LECTURA, lectura)
            put(COL_FECHA, fechaLectura)
        }
        return writableDatabase.insert(TABLA_MEDICIONES, null, valores)
    }

    fun obtenerMediciones(): List<RegistroMedicion> {
        val resultado = mutableListOf<RegistroMedicion>()
        val cursor = readableDatabase.query(
            TABLA_MEDICIONES,
            arrayOf(COL_ID, COL_TIPO, COL_LECTURA, COL_FECHA),
            null,
            null,
            null,
            null,
            "$COL_ID DESC"
        )

        cursor.use {
            val idxId = it.getColumnIndexOrThrow(COL_ID)
            val idxTipo = it.getColumnIndexOrThrow(COL_TIPO)
            val idxLectura = it.getColumnIndexOrThrow(COL_LECTURA)
            val idxFecha = it.getColumnIndexOrThrow(COL_FECHA)

            while (it.moveToNext()) {
                val tipo = TipoMedidor.desdeNombre(it.getString(idxTipo))
                resultado.add(
                    RegistroMedicion(
                        id = it.getLong(idxId),
                        tipoMedidor = tipo,
                        lectura = it.getDouble(idxLectura),
                        fechaLectura = it.getString(idxFecha)
                    )
                )
            }
        }
        return resultado
    }

    companion object {
        private const val NOMBRE_BD = "control_medidores.db"
        private const val VERSION_BD = 1
        private const val TABLA_MEDICIONES = "mediciones"
        private const val COL_ID = "id"
        private const val COL_TIPO = "tipoMedidor"
        private const val COL_LECTURA = "lectura"
        private const val COL_FECHA = "fechaLectura"
    }
}