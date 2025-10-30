package com.example.cafeteria.vista

import android.os.Bundle
import android.content.Intent
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cafeteria.R
import com.example.cafeteria.contratos.MainContract
import com.example.cafeteria.model.CafeRepository
import com.example.cafeteria.presenter.MainPresenter
import com.example.cafeteria.vista.DetailActivity

class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var presenter: MainContract.Presenter
    private lateinit var spinner: Spinner
    private lateinit var botonDetalles: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        spinner = findViewById(R.id.tipos)
        botonDetalles = findViewById(R.id.btnDetalles)

        presenter = MainPresenter(CafeRepository())
        presenter.attachView(this)
        presenter.cargarCafes()

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presenter.seleccionarCafe(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        botonDetalles.setOnClickListener {
            presenter.verDetalles()
        }
    }

    override fun mostrarCafes(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    override fun irADetalles(idCafe: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("CAFE_ID", idCafe)
        startActivity(intent)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detachView()
    }
}