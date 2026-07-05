package com.example.myapplication.ui.theme.model

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.Task

class TaskViewModel : ViewModel() {

    // Estado de la lista de tareas
    val tasks = mutableStateListOf(
        Task(1, "Comprar comida", "Ir al supermercado y comprar jugo, huevos y pan, para mi desayuno."),
        Task(2, "Estudiar sobre la clase", "Repasar ciertos casos para lo que es github y parte de las clases en kotlin."),
        Task(3, "Hacer ejercicio", "despues del trabajo tengo que ir al gym."),
        Task(4, "Pagar facturas", "Pagar lo que es el aire y la visa.")
    )

    fun getTaskById(id: Int): Task? {
        return tasks.find { it.id == id }
    }
}