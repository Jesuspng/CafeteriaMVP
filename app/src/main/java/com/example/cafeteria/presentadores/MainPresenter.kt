package com.example.cafeteria.presenter

import com.example.cafeteria.model.CafeRepository
import com.example.cafeteria.model.VariedadCafe
import com.example.cafeteria.contratos.MainContract
import com.example.cafeteria.contratos.DetailContract

class MainPresenter(private val repository: CafeRepository) : MainContract.Presenter {

    private var view: MainContract.View? = null
    private var listaCafes = listOf<VariedadCafe>()
    private var cafeSeleccionadoId: Int? = null

    override fun attachView(view: MainContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun cargarCafes() {
        listaCafes = repository.obtenerVariedades()
        val nombres = listaCafes.map { it.nombre }
        view?.mostrarCafes(nombres)
    }

    override fun seleccionarCafe(posicion: Int) {
        if (posicion in listaCafes.indices) {
            cafeSeleccionadoId = listaCafes[posicion].id
        } else {
            cafeSeleccionadoId = null
        }
    }

    override fun verDetalles() {
        cafeSeleccionadoId?.let {
            view?.irADetalles(it)
        } ?: view?.mostrarError("Selecciona una variedad primero.")
    }
}

