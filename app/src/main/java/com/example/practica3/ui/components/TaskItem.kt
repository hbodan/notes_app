package com.example.practica3.ui.components

import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import com.example.practica3.ui.data.Task
import com.example.practica3.ui.data.TaskStatus
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TaskItem(task: Task, onStatusChange: (TaskStatus) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(task.title, fontWeight = FontWeight.Bold)
                Text(task.description, style = MaterialTheme.typography.bodySmall, color = Color.Gray)

                Surface(
                    color = when(task.status) {
                        TaskStatus.EN_ESPERA -> Color(0xFFEADDFF)
                        TaskStatus.EN_PROCESO -> Color(0xFFD0BCFF)
                        TaskStatus.FINALIZADO -> Color(0xFFB0FFB9)
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text(task.status.name, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), style = MaterialTheme.typography.labelSmall)
                }
            }
            IconButton(onClick = { onStatusChange(TaskStatus.EN_PROCESO) }) { Icon(Icons.Default.PlayArrow, null, tint = Color(0xFF7E86F2)) }
            IconButton(onClick = { onStatusChange(TaskStatus.FINALIZADO) }) { Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF4CAF50)) }
        }
    }
}