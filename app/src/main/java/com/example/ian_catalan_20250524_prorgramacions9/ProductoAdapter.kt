package com.example.ian_catalan_20250524_prorgramacions9

import android.view.*
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ian_catalan_20250524_prorgramacions9.model.Producto

class ProductoAdapter(
    private val productos: MutableList<Producto>,
    private val onEliminar: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    inner class ProductoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView),
        View.OnLongClickListener {

        private lateinit var producto: Producto

        init {
            itemView.setOnLongClickListener(this)
        }

        fun bind(p: Producto) {
            this.producto = p
            itemView.findViewById<TextView>(R.id.tvNombre).text = "Nombre: ${p.nombre}"
            itemView.findViewById<TextView>(R.id.tvCantidad).text = "Cantidad: ${p.cantidad}"
            itemView.findViewById<TextView>(R.id.tvPrecioEuro).text = "€ ${p.precioEuro}"
            itemView.findViewById<TextView>(R.id.tvPrecioCLP).text = "CLP ${p.precioCLP.toInt()}"
            itemView.findViewById<TextView>(R.id.tvLugar).text = "Destino: ${p.lugarExportacion}"
        }

        override fun onLongClick(v: View?): Boolean {
            val popup = PopupMenu(v?.context, v)
            popup.menuInflater.inflate(R.menu.menu_contextual, popup.menu)
            popup.setOnMenuItemClickListener {
                when (it.itemId) {
                    R.id.menuEliminar -> {
                        onEliminar(producto)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
            return true
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    override fun getItemCount(): Int = productos.size

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        holder.bind(productos[position])
    }

    fun actualizarLista(nuevaLista: List<Producto>) {
        productos.clear()
        productos.addAll(nuevaLista)
        notifyDataSetChanged()
    }
}
