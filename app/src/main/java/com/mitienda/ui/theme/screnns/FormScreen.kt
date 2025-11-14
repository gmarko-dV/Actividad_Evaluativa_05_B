package com.mitienda.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.mitienda.data.local.Producto
import com.mitienda.ui.theme.ProductoViewModel

@Composable
fun FormScreen(
    viewModel: ProductoViewModel,
    producto: Producto?,
    onCancel: () -> Unit
) {
    val context = LocalContext.current

    var nombre by remember { mutableStateOf(producto?.nombre ?: "") }
    var categoria by remember { mutableStateOf(producto?.categoria ?: "") }
    var precio by remember { mutableStateOf(producto?.precio?.toString() ?: "") }
    var stock by remember { mutableStateOf(producto?.stock?.toString() ?: "") }
    var codigoBarras by remember { mutableStateOf(producto?.codigoBarras ?: "") }
    var descripcion by remember { mutableStateOf(producto?.descripcion ?: "") }

    val editando = producto != null

    Column(Modifier.padding(16.dp)) {

        OutlinedTextField(
            nombre,
            { nombre = it },
            label = { Text("Nombre (obligatorio)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            categoria,
            { categoria = it },
            label = { Text("Categoría") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            precio,
            { precio = it.filter { ch -> ch.isDigit() || ch == '.' } },
            label = { Text("Precio (> 0)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            stock,
            { stock = it.filter { ch -> ch.isDigit() } },
            label = { Text("Stock (>= 0)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            codigoBarras,
            { if (it.length <= 13) codigoBarras = it.filter { ch -> ch.isDigit() } },
            label = { Text("Código de Barras (13)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            descripcion,
            { descripcion = it },
            label = { Text("Descripción (opcional)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            OutlinedButton(onClick = onCancel) {
                Text("Cancelar")
            }

            Button(onClick = {

                if (nombre.isBlank()) {
                    Toast.makeText(context, "El nombre es obligatorio", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                val precioD = precio.toDoubleOrNull()
                if (precioD == null || precioD <= 0) {
                    Toast.makeText(context, "Precio inválido", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                val stockI = stock.toIntOrNull()
                if (stockI == null || stockI < 0) {
                    Toast.makeText(context, "Stock inválido", Toast.LENGTH_SHORT).show()
                    return@Button
                }
                if (codigoBarras.length != 13) {
                    Toast.makeText(context, "El código debe tener 13 dígitos", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val nuevo = Producto(
                    idProducto = producto?.idProducto ?: 0,
                    nombre = nombre,
                    categoria = categoria,
                    precio = precioD,
                    stock = stockI,
                    codigoBarras = codigoBarras,
                    descripcion = descripcion
                )

                if (editando) {
                    viewModel.updateProducto(nuevo)
                    Toast.makeText(context, "Producto actualizado", Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.addProducto(nuevo) {
                        Toast.makeText(context, "Código de barras ya existe", Toast.LENGTH_SHORT).show()
                        return@addProducto
                    }
                    Toast.makeText(context, "Producto registrado", Toast.LENGTH_SHORT).show()
                }

                onCancel()

            }) {
                Text(if (editando) "Actualizar" else "Guardar")
            }
        }
    }
}
