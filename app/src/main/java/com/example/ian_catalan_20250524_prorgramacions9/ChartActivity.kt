package com.example.ian_catalan_20250524_prorgramacions9

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.utils.ColorTemplate
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class ChartActivity : AppCompatActivity() {

    private lateinit var barChart: BarChart

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chart)

        barChart = findViewById(R.id.barChart)

        val productos = ProductoStorage.obtenerProductos(this)
        val productosTop = productos.sortedByDescending { it.precioCLP }.take(4)

        val entries = ArrayList<BarEntry>()
        val labels = ArrayList<String>()

        productosTop.forEachIndexed { index, producto ->
            entries.add(BarEntry(index.toFloat(), producto.precioCLP.toFloat()))
            labels.add(producto.nombre)
        }

        val dataSet = BarDataSet(entries, "Productos más costosos (CLP)")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        val data = BarData(dataSet)

        barChart.data = data
        barChart.description.isEnabled = false
        barChart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        barChart.xAxis.position = XAxis.XAxisPosition.BOTTOM
        barChart.xAxis.granularity = 1f
        barChart.axisRight.isEnabled = false
        barChart.animateY(1500)
        barChart.invalidate()
    }
}
