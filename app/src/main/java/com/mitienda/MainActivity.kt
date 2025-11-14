package com.mitienda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.mitienda.data.local.Producto
import com.mitienda.ui.screens.FormScreen
import com.mitienda.ui.screens.ListScreen
import com.mitienda.ui.theme.ProductoViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: ProductoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            var mostrarForm by remember { mutableStateOf(false) }
            var productoEdit by remember { mutableStateOf<Producto?>(null) }

            if (mostrarForm) {
                FormScreen(
                    viewModel = viewModel,
                    producto = productoEdit,
                    onCancel = {
                        mostrarForm = false
                        productoEdit = null
                    }
                )
            } else {
                ListScreen(
                    viewModel = viewModel,
                    onAdd = {
                        productoEdit = null
                        mostrarForm = true
                    },
                    onEdit = { p ->
                        productoEdit = p
                        mostrarForm = true
                    }
                )
            }
        }
    }
}
