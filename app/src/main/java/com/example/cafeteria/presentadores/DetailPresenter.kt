package com.example.cafeteria.presenter

import com.example.cafeteria.model.CafeRepository
import com.example.cafeteria.model.VariedadCafe
import com.example.cafeteria.contratos.MainContract
import com.example.cafeteria.contratos.DetailContract

class DetailPresenter(private val repository: CafeRepository) : DetailContract.Presenter {

    private var view: DetailContract.View? = null
    private var cafeSeleccionado: VariedadCafe? = null

    override fun attachView(view: DetailContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun cargarDetalles(id: Int) {
        val cafe = repository.obtenerCafePorId(id)
        if (cafe != null) {
            cafeSeleccionado = cafe
            view?.mostrarDetalles(cafe.nombre, cafe.descripcion, cafe.precio, cafe.stock)
        } else {
            view?.mostrarError("No se encontró la variedad de café.")
        }
    }

    override fun calcularTotal(cantidadStr: String) {
        val cantidad = cantidadStr.toIntOrNull() ?: 0
        val cafe = cafeSeleccionado ?: return

        if (cantidad <= 0) {
            view?.mostrarError("Ingrese una cantidad válida.")
            view?.mostrarTotal(0.0)
            return
        }

        if (cantidad > cafe.stock) {
            view?.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            view?.mostrarTotal(0.0)
        } else {
            val total = cantidad * cafe.precio
            view?.ocultarError()
            view?.mostrarTotal(total)
        }
    }
}
