package com.rendi.renditriyadi_produk_app.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ProductDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        const val DATABASE_NAME = "product_sales.db"
        const val DATABASE_VERSION = 1
        const val TABLE_NAME = "Product"
        const val COL_ID = "id"
        const val COL_PRODUCT_CODE = "ProductCode"
        const val COL_PRODUCT_NAME = "ProductName"
        const val COL_PRODUCT_TYPE = "ProductType"
        const val COL_PRODUCT_SIZE = "ProductSize"
        const val COL_QTY = "Qty"
        const val COL_PRICE = "Price"
        const val COL_PIC = "Pic"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableSQL = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_PRODUCT_CODE TEXT,
                $COL_PRODUCT_NAME TEXT,
                $COL_PRODUCT_TYPE TEXT,
                $COL_PRODUCT_SIZE TEXT,
                $COL_QTY INTEGER,
                $COL_PRICE REAL,
                $COL_PIC TEXT
            )
        """.trimIndent()
        db.execSQL(createTableSQL)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }
}
