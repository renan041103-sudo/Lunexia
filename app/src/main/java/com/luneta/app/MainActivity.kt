package com.luneta.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.luneta.app.core.DeviceProfile
import com.luneta.app.ui.navigation.LunexiaApp
import com.luneta.app.ui.theme.LunexiaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val isTelevision = DeviceProfile.isTelevision(this)

        setContent {
            LunexiaTheme {
                AuthenticationScreen(isTelevision)
            }
        }
    }
}

@Composable
fun AuthenticationScreen(isTelevision: Boolean) {
    val auth = remember { FirebaseAuth.getInstance() }
    var currentUser by remember { mutableStateOf(auth.currentUser) }

    DisposableEffect(auth) {
        val listener = FirebaseAuth.AuthStateListener {
            currentUser = it.currentUser
        }
        auth.addAuthStateListener(listener)
        onDispose {
            auth.removeAuthStateListener(listener)
        }
    }

    if (currentUser != null) {
        LunexiaApp(isTelevision = isTelevision)
    } else {
        LoginScreen(auth)
    }
}

@Composable
fun LoginScreen(auth: FirebaseAuth) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isRegister by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "LUNEXIA",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = if (isRegister) "Crie sua conta" else "Entre na sua conta",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("E-mail") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Senha") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (email.isBlank() || password.length < 6) {
                    message = "Informe um e-mail e uma senha com pelo menos 6 caracteres."
                    return@Button
                }

                isLoading = true
                message = ""

                val task = if (isRegister) {
                    auth.createUserWithEmailAndPassword(email.trim(), password)
                } else {
                    auth.signInWithEmailAndPassword(email.trim(), password)
                }

                task.addOnCompleteListener { result ->
                    isLoading = false
                    if (!result.isSuccessful) {
                        message = result.exception?.localizedMessage
                            ?: "Não foi possível concluir a operação."
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (isLoading) "Aguarde..."
                else if (isRegister) "Criar conta"
                else "Entrar"
            )
        }

        TextButton(
            onClick = {
                isRegister = !isRegister
                message = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (isRegister) "Já tenho uma conta"
                else "Criar uma conta"
            )
        }

        if (!isRegister) {
            TextButton(
                onClick = {
                    if (email.isBlank()) {
                        message = "Digite seu e-mail primeiro."
                    } else {
                        isLoading = true
                        auth.sendPasswordResetEmail(email.trim())
                            .addOnCompleteListener { result ->
                                isLoading = false
                                message = if (result.isSuccessful) {
                                    "Enviamos um link de recuperação para seu e-mail."
                                } else {
                                    result.exception?.localizedMessage
                                        ?: "Não foi possível enviar o e-mail."
                                }
                            }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Esqueci minha senha")
            }
        }

        if (message.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = message,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}
