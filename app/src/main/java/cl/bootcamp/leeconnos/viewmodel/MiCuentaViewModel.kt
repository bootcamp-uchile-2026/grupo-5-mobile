package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.repositorio.AuthRepository
import cl.bootcamp.leeconnos.data.repositorio.ThemeRepository
import kotlinx.coroutines.launch


class MiCuentaViewModel(
    private val authRepository: AuthRepository,
    private val themeRepository: ThemeRepository
) : ViewModel() {

    fun onCerrarSesion() {

        viewModelScope.launch {
            authRepository.logout()
            themeRepository.clearTheme()
        }
    }
}