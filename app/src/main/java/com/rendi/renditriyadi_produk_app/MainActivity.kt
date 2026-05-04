package com.rendi.renditriyadi_produk_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.rendi.renditriyadi_produk_app.data.ProductDatabaseHelper
import com.rendi.renditriyadi_produk_app.data.ProductRepository
import com.rendi.renditriyadi_produk_app.ui.navigation.AppNavHost
import com.rendi.renditriyadi_produk_app.ui.theme.Renditriyadi_Produk_AppTheme
import com.rendi.renditriyadi_produk_app.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ProductViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val dbHelper = ProductDatabaseHelper(applicationContext)
                val repository = ProductRepository(dbHelper)
                return ProductViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Renditriyadi_Produk_AppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    AppNavHost(navController = navController, viewModel = viewModel)
                }
            }
        }
    }
}
