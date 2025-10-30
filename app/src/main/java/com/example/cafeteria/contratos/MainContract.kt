package com.example.cafeteria.contratos

interface MainContract {

    interface View {
        fun mostrarCafes(nombres: List<String>)
        fun irADetalles(idCafe: Int)
        fun mostrarError(mensaje: String)
    }

    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun cargarCafes()
        fun seleccionarCafe(posicion: Int)
        fun verDetalles()
    }
}
