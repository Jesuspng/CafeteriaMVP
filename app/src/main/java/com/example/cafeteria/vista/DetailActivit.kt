package com.example.cafeteria.vista

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cafeteria.R
import com.example.cafeteria.model.CafeRepository
import com.example.cafeteria.contratos.DetailContract
import com.example.cafeteria.presenter.DetailPresenter

class DetailActivity : AppCompatActivity(), DetailContract.View {

    private lateinit var presenter: DetailContract.Presenter
    private lateinit var txtNombre: TextView
    private lateinit var txtDescripcion: TextView
    private lateinit var txtPrecio: TextView
    private lateinit var txtStock: TextView
    private lateinit var txtTotal: TextView
    private lateinit var txtError: TextView
    private lateinit var edtCantidad: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detail_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtNombre = findViewById(R.id.txtNombre)
        txtDescripcion = findViewById(R.id.txtDescripcion)
        txtPrecio = findViewById(R.id.txtPrecio)
        txtStock = findViewById(R.id.txtStock)
        txtTotal = findViewById(R.id.txtTotal)
        txtError = findViewById(R.id.txtError)
        edtCantidad = findViewById(R.id.edtCantidad)

        presenter = DetailPresenter(CafeRepository())
        presenter.attachView(this)

        val idCafe = intent.getIntExtra("CAFE_ID", -1)
        presenter.cargarDetalles(idCafe)

        edtCantidad.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                presenter.calcularTotal(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun mostrarDetalles(nombre: String, descripcion: String, precio: Double, stock: Int) {
        txtNombre.text = nombre
        txtDescripcion.text = descripcion
        txtPrecio.text = "Precio: $${precio}"
        txtStock.text = "Stock: ${stock}"
    }

    override fun mostrarTotal(total: Double) {
        txtTotal.text = "Total a pagar: $${String.format("%.2f", total)}"
    }

    override fun mostrarError(mensaje: String) {
        txtError.text = mensaje
        txtError.visibility = TextView.VISIBLE
    }

    override fun ocultarError() {
        txtError.visibility = TextView.GONE
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detachView()
    }
}
