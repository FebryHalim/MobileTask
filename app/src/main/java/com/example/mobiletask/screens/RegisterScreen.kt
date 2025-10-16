package com.example.mobiletask.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobiletask.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(onRegistered: () -> Unit, authViewModel: AuthViewModel) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val err by authViewModel.error.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center) {
        Text("Register", style = MaterialTheme.typography.h5)
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            authViewModel.register(name.trim(), email.trim(), password.trim())
            onRegistered()
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Register")
        }
        if (!err.isNullOrEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text(err ?: "", color = MaterialTheme.colors.error)
        }
    }
}
