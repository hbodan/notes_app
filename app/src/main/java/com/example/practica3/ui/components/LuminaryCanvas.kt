package com.example.practica3.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practica3.ui.viewModel.TaskViewModel

@Composable
fun LuminaryCanvas(vm: TaskViewModel = viewModel()) {
    var t by remember { mutableStateOf("") }
    var d by remember { mutableStateOf("") }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Default.List, null) }, label = { Text("Tasks") })
            }
        },
        containerColor = Color(0xFFF3EFFF)
    ) { p ->
        Column(modifier = Modifier.padding(p).padding(16.dp)) {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Nueva Tarea", style = MaterialTheme.typography.titleLarge)
                    OutlinedTextField(value = t, onValueChange = { t = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = d, onValueChange = { d = it }, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth())
                    Button(onClick = { if(t.isNotBlank()){ vm.addTask(t,d); t=""; d="" } }, modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) { Text("Guardar") }
                }
            }
            Spacer(Modifier.height(20.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(vm.tasks) { task -> TaskItem(task) { vm.updateStatus(task.id, it) } }
            }
        }
    }
}