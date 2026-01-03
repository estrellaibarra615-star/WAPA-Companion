package com.example.wapacompanion.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import com.example.wapacompanion.viewmodel.ProfesorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    profesorViewModel: ProfesorViewModel,
    onNavegarLogin: () -> Unit
) {

    LaunchedEffect(profesorViewModel.registroExitoso) {
        if (profesorViewModel.registroExitoso) {
            profesorViewModel.limpiarMensajes()
            onNavegarLogin()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "WAPA - Registro",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )


        OutlinedTextField(
            label = { Text("Usuario") },
            value = profesorViewModel.nombre,
            onValueChange = { profesorViewModel.nombreChange(it) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
        )
        Spacer(Modifier.height(16.dp))


        OutlinedTextField(
            label = { Text("Correo electrónico") },
            value = profesorViewModel.email,
            onValueChange = { profesorViewModel.emailChange(it) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
        )
        Spacer(Modifier.height(16.dp))


        OutlinedTextField(
            label = { Text("Contraseña") },
            value = profesorViewModel.registerPassword,
            onValueChange = { profesorViewModel.registerPasswordChange(it) },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
        )
        Spacer(Modifier.height(16.dp))


        OutlinedTextField(
            label = { Text("Confirmar contraseña") },
            value = profesorViewModel.confirmPassword,
            onValueChange = { profesorViewModel.confirmPasswordChange(it) },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
        )
        Spacer(Modifier.height(16.dp))


        if (profesorViewModel.mensajeError.isNotEmpty()) {
            Text(
                text = profesorViewModel.mensajeError,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 30.dp)
            )
            Spacer(Modifier.height(8.dp))
        }


        Button(
            onClick = {
                profesorViewModel.registrar()
            },
            enabled = !profesorViewModel.isCargando,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
        ) {
            Text(if (profesorViewModel.isCargando) "Registrando..." else "Registrarse")
        }

        Spacer(Modifier.height(16.dp))


        TextButton(
            onClick = {
                profesorViewModel.resetearRegistro()
                onNavegarLogin()
            },
            modifier = Modifier.padding(horizontal = 30.dp)
        ) {
            Text("¿Ya tienes cuenta? Inicia sesión")
        }
    }
}