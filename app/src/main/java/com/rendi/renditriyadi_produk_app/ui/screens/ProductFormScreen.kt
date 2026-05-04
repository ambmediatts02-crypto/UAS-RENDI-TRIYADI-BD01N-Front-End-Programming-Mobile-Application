package com.rendi.renditriyadi_produk_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.rendi.renditriyadi_produk_app.data.Product
import com.rendi.renditriyadi_produk_app.viewmodel.ProductViewModel
import com.rendi.renditriyadi_produk_app.viewmodel.ProductViewModel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductFormScreen(
    navController: NavController,
    viewModel: ProductViewModel,
    productId: Int? = null
) {
    val idToUse = productId ?: 0
    var name by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var size by remember { mutableStateOf("") }
    var pic by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isEditing = idToUse > 0

    // Load existing product if editing
    LaunchedEffect(idToUse) {
        if (isEditing) viewModel.loadProductForEdit(idToUse)
    }

    // Handle form population
    LaunchedEffect(uiState) {
        if (uiState is UiState.FormLoaded) {
            val p = (uiState as UiState.FormLoaded).product
            p?.let {
                name = it.productName
                code = it.productCode
                type = it.productType
                size = it.productSize
                pic = it.pic
                quantity = it.qty.toString()
                price = it.price.toString()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Edit Product" else "Add Product") },
                navigationIcon = {
                    IconButton(onClick = {
                        viewModel.resetState()
                        navController.popBackStack()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TextField(value = name, onValueChange = { name = it }, label = { Text("Product Name") }, modifier = Modifier.fillMaxWidth())
            TextField(value = code, onValueChange = { code = it }, label = { Text("Product Code") }, modifier = Modifier.fillMaxWidth())
            TextField(value = type, onValueChange = { type = it }, label = { Text("Type") }, modifier = Modifier.fillMaxWidth())
            TextField(value = size, onValueChange = { size = it }, label = { Text("Size") }, modifier = Modifier.fillMaxWidth())
            TextField(value = pic, onValueChange = { pic = it }, label = { Text("Image URI (optional)") }, modifier = Modifier.fillMaxWidth())
            TextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantity") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
            TextField(value = price, onValueChange = { price = it }, label = { Text("Price") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    if (name.isBlank() || code.isBlank() || type.isBlank()) return@Button
                    val product = Product(
                        id = idToUse,
                        productName = name,
                        productCode = code,
                        productType = type,
                        productSize = size,
                        pic = pic,
                        qty = quantity.toIntOrNull() ?: 0,
                        price = price.toDoubleOrNull() ?: 0.0
                    )
                    viewModel.saveProduct(product)
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState !is UiState.Loading
            ) {
                Text(if (uiState is UiState.Loading) "Saving..." else "Save")
            }

            if (uiState is UiState.Error) {
                Text(
                    text = (uiState as UiState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}
