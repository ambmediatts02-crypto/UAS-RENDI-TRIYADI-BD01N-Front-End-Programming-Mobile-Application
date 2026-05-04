package com.rendi.renditriyadi_produk_app.ui

sealed class ProductScreens(val route: String) {
    object Splash : ProductScreens("splash")
    object Dashboard : ProductScreens("dashboard")
    object ProductList : ProductScreens("product_list")
    object ProductForm : ProductScreens("product_form")
}
