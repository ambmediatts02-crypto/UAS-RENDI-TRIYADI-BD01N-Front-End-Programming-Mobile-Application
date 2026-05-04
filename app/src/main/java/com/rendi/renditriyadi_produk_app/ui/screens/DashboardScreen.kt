package com.rendi.renditriyadi_produk_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rendi.renditriyadi_produk_app.viewmodel.ProductViewModel
import com.rendi.renditriyadi_produk_app.data.Product

@Composable
fun DashboardScreen(navController: NavHostController, viewModel: ProductViewModel) {
    val products by viewModel.products.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Product Dashboard", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(bottom = 16.dp))

        if (products.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("No products found", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Tap below to add your first product", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { navController.navigate("add_product") }) { Text("Add Product") }
                }
            }
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(products, key = { it.id }) { product ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("🔖 Code: ${product.productCode}", style = MaterialTheme.typography.titleMedium)
                            Text("📝 Name: ${product.productName}")
                            Text("🏷 Type: ${product.productType} | 📏 Size: ${product.productSize}")
                            Text("📦 Qty: ${product.qty} | 💰 Price: $${String.format("%.2f", product.price)}")
                            if (product.pic.isNotBlank()) Text("🖼 Pic: ${product.pic}")
                            Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                                OutlinedButton(onClick = { navController.navigate("edit_product/${product.id}") }) { Text("Update") }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(onClick = { viewModel.deleteProduct(product.id) }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
            Button(onClick = { navController.navigate("add_product") }, modifier = Modifier.align(Alignment.End).padding(top = 16.dp)) {
                Text("Add Product")
            }
        }
    }
}
