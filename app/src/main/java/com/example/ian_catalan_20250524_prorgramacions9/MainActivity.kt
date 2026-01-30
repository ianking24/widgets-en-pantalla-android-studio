
package com.example.ian_catalan_20250524_prorgramacions9

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ian_catalan_20250524_prorgramacions9.database.AppDatabase
import com.example.ian_catalan_20250524_prorgramacions9.model.Producto
import com.example.ian_catalan_20250524_prorgramacions9.model.EuroResponse
import com.example.ian_catalan_20250524_prorgramacions9.network.EuroApiService
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.content.Intent


class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ProductoAdapter
    private lateinit var db: AppDatabase
    private lateinit var productoDao: com.example.ian_catalan_20250524_prorgramacions9.database.ProductoDao
    private var euroValue: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)
        productoDao = db.productoDao()

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewProductos)
        adapter = ProductoAdapter(mutableListOf()) { producto ->
            eliminarProducto(producto)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
        registerForContextMenu(recyclerView)

        obtenerEuroYActualizarLista()

        findViewById<Button>(R.id.btnAgregarProducto).setOnClickListener {
            mostrarDialogoAgregarProducto()
        }

        findViewById<Button>(R.id.btnVerGrafico).setOnClickListener {
            startActivity(Intent(this, ChartActivity::class.java))
        }
    }

    private fun obtenerEuroYActualizarLista() {
        lifecycleScope.launch {
            try {
                val retrofit = Retrofit.Builder()
                    .baseUrl(EuroApiService.BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()

                val service = retrofit.create(EuroApiService::class.java)
                val response: EuroResponse = service.getEuroValue()
                euroValue = response.serie.first().valor
                Log.d("EURO", "Valor actual del euro: $euroValue")
                cargarProductos()
            } catch (e: Exception) {
                Log.e("API_ERROR", "Error al obtener el valor del euro", e)
                Toast.makeText(this@MainActivity, "Error al obtener valor del euro", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun cargarProductos() {
        lifecycleScope.launch {
            val productos = productoDao.obtenerTodos()
            adapter.actualizarLista(productos)
        }
    }

    private fun mostrarDialogoAgregarProducto() {
        val layout = layoutInflater.inflate(R.layout.dialogo_agregar_producto, null)
        val nombre = layout.findViewById<EditText>(R.id.etNombre)
        val cantidad = layout.findViewById<EditText>(R.id.etCantidad)
        val precioEuro = layout.findViewById<EditText>(R.id.etPrecioEuro)
        val lugar = layout.findViewById<EditText>(R.id.etLugar)

        AlertDialog.Builder(this)
            .setTitle("Agregar Producto")
            .setView(layout)
            .setPositiveButton("Agregar") { _, _ ->
                val nombreVal = nombre.text.toString()
                val cantidadVal = cantidad.text.toString().toIntOrNull() ?: 0
                val precioEuroVal = precioEuro.text.toString().toDoubleOrNull() ?: 0.0
                val lugarVal = lugar.text.toString()
                val precioCLP = precioEuroVal * euroValue

                val producto = Producto(
                    nombre = nombreVal,
                    cantidad = cantidadVal,
                    precioEuro = precioEuroVal,
                    precioCLP = precioCLP,
                    lugarExportacion = lugarVal
                )

                lifecycleScope.launch {
                    productoDao.insertar(producto)
                    Log.d("DB", "Producto insertado: $producto")
                    Toast.makeText(this@MainActivity, "Producto cargado correctamente", Toast.LENGTH_SHORT).show()
                    cargarProductos()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun eliminarProducto(producto: Producto) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Producto")
            .setMessage("¿Deseas eliminar el producto ${producto.nombre}?")
            .setPositiveButton("Sí") { _, _ ->
                lifecycleScope.launch {
                    productoDao.eliminar(producto)
                    Log.d("DB", "Producto eliminado: $producto")
                    cargarProductos()
                }
            }
            .setNegativeButton("No", null)
            .show()
    }
}
