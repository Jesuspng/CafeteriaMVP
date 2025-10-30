package com.example.cafeteria.contratos

interface DetailContract {

    interface View {
        fun mostrarDetalles(nombre: String, descripcion: String, precio: Double, stock: Int)
        fun mostrarTotal(total: Double)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }

    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun cargarDetalles(id: Int)
        fun calcularTotal(cantidadStr: String)
    }
}

