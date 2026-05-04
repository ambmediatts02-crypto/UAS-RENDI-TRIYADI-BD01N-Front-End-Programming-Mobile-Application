package com.rendi.renditriyadi_produk_app.data

import android.content.ContentValues
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductRepository(private val dbHelper: ProductDatabaseHelper) {

    suspend fun getAllProducts(): List<Product> = withContext(Dispatchers.IO) {
        val list = mutableListOf<Product>()
        val db = dbHelper.readableDatabase
        val query = "SELECT * FROM ${ProductDatabaseHelper.TABLE_NAME} ORDER BY id DESC"
        db.rawQuery(query, null).use { cursor ->
            if (cursor.moveToFirst()) {
                do {
                    list.add(
                        Product(
                            id = cursor.getInt(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_ID)),
                            productCode = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_CODE)),
                            productName = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_NAME)),
                            productType = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_TYPE)),
                            productSize = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_SIZE)),
                            qty = cursor.getInt(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_QTY)),
                            price = cursor.getDouble(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRICE)),
                            pic = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PIC))
                        )
                    )
                } while (cursor.moveToNext())
            }
        }
        list
    }

    suspend fun getProductById(id: Int): Product? = withContext(Dispatchers.IO) {
        val db = dbHelper.readableDatabase
        val query = "SELECT * FROM ${ProductDatabaseHelper.TABLE_NAME} WHERE ${ProductDatabaseHelper.COL_ID} = ?"
        db.rawQuery(query, arrayOf(id.toString())).use { cursor ->
            if (cursor.moveToFirst()) {
                return@withContext Product(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_ID)),
                    productCode = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_CODE)),
                    productName = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_NAME)),
                    productType = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_TYPE)),
                    productSize = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRODUCT_SIZE)),
                    qty = cursor.getInt(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_QTY)),
                    price = cursor.getDouble(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PRICE)),
                    pic = cursor.getString(cursor.getColumnIndexOrThrow(ProductDatabaseHelper.COL_PIC))
                )
            }
        }
        null
    }

    suspend fun insertProduct(product: Product) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(ProductDatabaseHelper.COL_PRODUCT_CODE, product.productCode)
            put(ProductDatabaseHelper.COL_PRODUCT_NAME, product.productName)
            put(ProductDatabaseHelper.COL_PRODUCT_TYPE, product.productType)
            put(ProductDatabaseHelper.COL_PRODUCT_SIZE, product.productSize)
            put(ProductDatabaseHelper.COL_QTY, product.qty)
            put(ProductDatabaseHelper.COL_PRICE, product.price)
            put(ProductDatabaseHelper.COL_PIC, product.pic)
        }
        db.insert(ProductDatabaseHelper.TABLE_NAME, null, values)
    }

    suspend fun updateProduct(product: Product) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(ProductDatabaseHelper.COL_PRODUCT_CODE, product.productCode)
            put(ProductDatabaseHelper.COL_PRODUCT_NAME, product.productName)
            put(ProductDatabaseHelper.COL_PRODUCT_TYPE, product.productType)
            put(ProductDatabaseHelper.COL_PRODUCT_SIZE, product.productSize)
            put(ProductDatabaseHelper.COL_QTY, product.qty)
            put(ProductDatabaseHelper.COL_PRICE, product.price)
            put(ProductDatabaseHelper.COL_PIC, product.pic)
        }
        db.update(
            ProductDatabaseHelper.TABLE_NAME,
            values,
            "${ProductDatabaseHelper.COL_ID} = ?",
            arrayOf(product.id.toString())
        )
    }

    suspend fun deleteProduct(id: Int) = withContext(Dispatchers.IO) {
        val db = dbHelper.writableDatabase
        db.delete(
            ProductDatabaseHelper.TABLE_NAME,
            "${ProductDatabaseHelper.COL_ID} = ?",
            arrayOf(id.toString())
        )
    }
}
