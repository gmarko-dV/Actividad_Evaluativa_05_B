package com.mitienda.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mitienda.data.local.Producto
import com.mitienda.ui.theme.ProductoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    viewModel: ProductoViewModel,
    onAdd: () -> Unit,
    onEdit: (Producto) -> Unit
) {
    val productos by viewModel.productos.collectAsState()
    var query by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(
            value = query,
            onValueChange = {
                query = it
                viewModel.setSearchQuery(it)
            },
            label = { Text("Buscar por nombre o categoría") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onAdd,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Producto")
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(productos) { prod ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                ) {
                    Column(Modifier.padding(12.dp)) {

                        Text("Nombre: ${prod.nombre}")
                        Text("Categoría: ${prod.categoria}")
                        Text("Precio: S/. ${prod.precio}")
                        Text("Stock: ${prod.stock}")
                        Text("Código: ${prod.codigoBarras}")

                        Spacer(Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Button(onClick = { onEdit(prod) }) {
                                Text("Editar")
                            }
                            Button(
                                onClick = { viewModel.deleteProducto(prod) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                            ) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}
