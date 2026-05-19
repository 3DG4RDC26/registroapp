package ni.edu.uam.registroapp.ui.theme.viewmodel

import android.os.Message
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ni.edu.uam.registroapp.data.model.Carrera
import ni.edu.uam.registroapp.data.remote.RetrofitCliente

sealed class UiState
object Loading : UiState()
data class Succes(val data: List<Carrera>) : UiState()
data class Error(val message: String) : UiState()

class CarreraViewModel {
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        cargarCarreras()
    }

    private fun cargarCarreras() {
        viewModelScope.launch{
            try {
                val lista = RetrofitCliente.api.listar()
                _uiState.value = UiState.Success(lista)
            }catch (e: Exception) {
                _uiState.value = UiState.Error(
                    "No se pudo conectar con el servidor.\n" +
                    "Verifique que la API este activa y que el dispositivo este en la misma red"
                )
            }
        }
    }
}