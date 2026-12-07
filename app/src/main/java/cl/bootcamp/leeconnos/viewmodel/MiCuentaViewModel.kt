package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.repositorio.AuthRepository
import kotlinx.coroutines.launch


class MiCuentaViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    fun onCerrarSesion() {

        viewModelScope.launch {
            authRepository.logout()
        }
    }
}