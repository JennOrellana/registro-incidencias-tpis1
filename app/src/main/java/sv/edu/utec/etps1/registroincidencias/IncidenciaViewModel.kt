package sv.edu.utec.etps1.registroincidencias

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class IncidenciaViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).incidenciaDao()

    // Flujo reactivo que escucha los registros guardados en Room
    val incidencias: Flow<List<Incidencia>> = dao.listar()

    var titulo by mutableStateOf("")
        private set

    var descripcion by mutableStateOf("")
        private set

    var prioridad by mutableStateOf("Baja")
        private set

    var mensaje by mutableStateOf("Aún no hay reporte creado")
        private set

    fun actualizarTitulo(valor: String) {
        titulo = valor
    }

    fun actualizarDescripcion(valor: String) {
        descripcion = valor
    }

    fun actualizarPrioridad(valor: String) {
        prioridad = valor
    }

    fun guardarIncidencia() {
        if (titulo.isBlank()) {
            mensaje = "Por favor, escribe un título antes de guardar."
            return
        }

        val nueva = Incidencia(
            titulo = titulo.trim(),
            descripcion = descripcion.trim(),
            prioridad = prioridad
        )

        viewModelScope.launch {
            dao.insertar(nueva)
            mensaje = "Guardado en Room: ${nueva.titulo} [${nueva.prioridad}]"
            titulo = ""
            descripcion = ""
        }
    }
}