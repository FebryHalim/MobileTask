package com.example.mobiletask.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobiletask.viewmodel.AuthViewModel

@Composable
fun ProfileScreen(authViewModel: AuthViewModel) {
    val user by authViewModel.user.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Profile", style = MaterialTheme.typography.h5)
        Spacer(Modifier.height(12.dp))
        if (user != null) {
            Text("Name: ${user!!.name}")
            Spacer(Modifier.height(8.dp))
            Text("Email: ${user!!.email}")
        } else {
            Text("No user logged in")
        }
    }
}
