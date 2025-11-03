package com.example.login002v.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.login002v.data.model.Producto
import com.example.login002v.viewmodel.ProductoViewModel
import com.example.login002v.R



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductoFormScreen(
    navController: NavController,
    nombre: String,
    precio: String
) { // Inicio

    var cantidad by remember { mutableStateOf(TextFieldValue("")) }
    var direccion by remember { mutableStateOf(TextFieldValue("")) }

    var conPapas by remember { mutableStateOf(false) }
    var agrandarBebida by remember { mutableStateOf(false) }

    // conexión a viewmodel
    val viewModel: ProductoViewModel = viewModel()

    // Observar los datos en tiempo real
    val productos: List<Producto> by viewModel.productos.collectAsState()

    // Estado para manejar el precio con descuento
    var precioConDescuento by remember { mutableStateOf(precio) }

    Scaffold(
        bottomBar = {
            BottomAppBar {
                // Contenido Barra inferior
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id =R.drawable.catan),
                contentDescription = "Imagen Producto",
                modifier = Modifier
                    .height(150.dp)
                    .fillMaxWidth()

            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = nombre, style = MaterialTheme.typography.headlineSmall)

            // Mostrar precio actualizado
            Text(
                text = "Precio: $precioConDescuento",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                label = { Text("Cantidad") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Botón para aplicar descuento
            Button(
                onClick = {
                    val precioNumerico =
                        precio.filter { it.isDigit() || it == '.' }.toDoubleOrNull()
                    if (precioNumerico != null) {
                        val descuento = precioNumerico * 0.20
                        val nuevoPrecio = precioNumerico - descuento
                        precioConDescuento = "$${"%.2f".format(nuevoPrecio)}"
                    }
                }
            ) {
                Text("Aplicar 20% Descuento")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Confirmar pedido con el precio actualizado
            Button(
                onClick = {
                    val producto = Producto(
                        nombre = nombre,
                        precio = precioConDescuento, // 👈 ahora guarda el precio con descuento
                        cantidad = cantidad.text,
                        direccion = direccion.text,
                        conPapas = conPapas,
                        agrandarBebida = agrandarBebida
                    )
                    viewModel.guardarProducto(producto)

                    // limpiar datos
                    cantidad = TextFieldValue("")
                    direccion = TextFieldValue("")
                    conPapas = false
                    agrandarBebida = false
                },
                enabled = cantidad.text.isNotBlank() && direccion.text.isNotBlank()
            ) {
                Text("Confirmar Pedido")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Mostrar los Productos guardados
            Text("Pedidos realizados: ", style = MaterialTheme.typography.headlineSmall)

            if (productos.isNotEmpty()) {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(productos) { producto ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(
                                    text = "${producto.nombre} - ${producto.precio}",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Text(
                                    text = "Cantidad: ${producto.cantidad}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = "Dirección: ${producto.direccion}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            } else {
                Text(
                    "No hay pedidos realizados",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
