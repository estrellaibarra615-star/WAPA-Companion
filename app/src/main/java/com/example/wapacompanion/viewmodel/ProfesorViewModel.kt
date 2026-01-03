package com.example.wapacompanion.viewmodel

import com.example.wapacompanion.repository.ProfesorRepository
import com.example.wapacompanion.data.model.ProfesorModel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProfesorViewModel (

) : ViewModel() {

    private val profesorRepository = ProfesorRepository()


    var user by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set


    var nombre by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var registerPassword by mutableStateOf("")
        private set
    var confirmPassword by mutableStateOf("")
        private set


    var isCargando by mutableStateOf(false)
        private set
    var mensajeError by mutableStateOf("")
        private set
    var registroExitoso by mutableStateOf(false)
        private set


    fun userChange(nuevoUser: String) {
        user = nuevoUser
    }
    fun passwordChange(nuevaPassword: String) {
        password = nuevaPassword
    }


    fun nombreChange(nuevoNombre: String) {
        nombre = nuevoNombre
    }
    fun emailChange(nuevoEmail: String) {
        email = nuevoEmail
    }
    fun registerPasswordChange(nuevaPassword: String) {
        registerPassword = nuevaPassword
    }
    fun confirmPasswordChange(nuevaPassword: String) {
        confirmPassword = nuevaPassword
    }


    fun limpiarMensajes() {
        mensajeError = ""
        registroExitoso = false
    }


    fun login() {
        val request = ProfesorModel(
            user_profesor = user,
            correo = "",
            contrasena = password
        )

        viewModelScope.launch {
            try {
                isCargando = true
                val exito = profesorRepository.login(request)
                if (exito) {
                    mensajeError = ""
                    // Login exitoso
                } else {
                    mensajeError = "Usuario o contraseña incorrectos"
                }
            } catch (e: Exception) {
                mensajeError = "Error al iniciar sesión: ${e.message}"
            } finally {
                isCargando = false
            }
        }
    }


    fun registrar() {

        if (
            nombre.isBlank() ||
            email.isBlank() ||
            registerPassword.isBlank() ||
            confirmPassword.isBlank()
        ) {
            mensajeError = "Llene todos los campos"
            return
        }
        if (email.isBlank()) {
            mensajeError = "El correo es requerido"
            return
        }

        if (!email.contains("@") || !email.contains(".")) {
            mensajeError = "Ingresa un correo válido (ejemplo: usuario@dominio.com)"
            return
        }
        if (registerPassword.isBlank()) {
            mensajeError = "La contraseña es requerida"
            return
        }
        if (registerPassword.length < 6) {
            mensajeError = "La contraseña debe tener al menos 6 caracteres"
            return
        }
        if (registerPassword != confirmPassword) {
            mensajeError = "Las contraseñas no coinciden"
            return
        }


        val nuevoProfesor = ProfesorModel(
            user_profesor = nombre,
            correo = email,
            contrasena = registerPassword
        )

        viewModelScope.launch {
            try {
                isCargando = true
                mensajeError = ""


                val exito = profesorRepository.registrar(nuevoProfesor)

                if (exito) {

                    registroExitoso = true


                    nombreChange("")
                    emailChange("")
                    registerPasswordChange("")
                    confirmPasswordChange("")
                }

            } catch (e: Exception) {
                mensajeError = "Error al registrar: ${e.message}"
                registroExitoso = false
            } finally {
                isCargando = false
            }
        }
    }


    fun resetearRegistro() {
        nombreChange("")
        emailChange("")
        registerPasswordChange("")
        confirmPasswordChange("")
        limpiarMensajes()
    }
}