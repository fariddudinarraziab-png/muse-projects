package com.fariddudin.multiagent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Data lokal contoh. Nanti bisa diganti dari repository / bridge antrean tugas.
data class Agent(val name: String, val role: String, val status: String, val note: String)
data class AgentTask(val title: String, val project: String, val owner: String, val status: String)
data class ProjectInfo(val name: String, val description: String, val status: String)

val agents = listOf(
    Agent("Muse Utama", "Koordinator & QC", "Siaga", "Membagi tugas, memeriksa hasil, laporan ke pemilik."),
    Agent("Agen Teman", "Riset & Naskah", "Menunggu tugas", "Riset fakta dan naskah dari brief singkat."),
    Agent("Agen Visual", "Visual & Produksi", "Menunggu tugas", "Gambar, klip video AI, dan editing per adegan."),
    Agent("Agen Suara", "Suara, Subtitle, Editing", "Menunggu tugas", "Voice-over, subtitle sinkron, dan perakitan final.")
)

val tasks = listOf(
    AgentTask("Audisi suara anak native-audio", "Project A — Edukasi Anak", "Muse Utama", "Menunggu keputusan pemilik"),
    AgentTask("Pilot Cerita Kehidupan", "Project B — Pengetahuan & Kehidupan", "Agen Teman", "Menunggu topik"),
    AgentTask("Bridge antrean tugas studio", "Production Studio", "Muse Utama", "Selesai, teruji 19/19"),
    AgentTask("Aplikasi Multi Agent Hub", "Repository muse-projects", "Muse Utama", "Berjalan")
)

val projects = listOf(
    ProjectInfo("Project A — Serial Video Edukasi Anak", "12 kategori YouTube Kids, karakter orisinal, interaktif + lagu.", "Aktif"),
    ProjectInfo("Project B — Konten Pengetahuan & Kehidupan", "Cerita Kehidupan, Seputar Sejarah, Kamu Jadi Tau, dll.", "Aktif"),
    ProjectInfo("Production Studio Bridge", "Antrean tugas antar agen dengan gerbang persetujuan pemilik.", "Uji coba"),
    ProjectInfo("Multi-Mailbox Manager", "Dashboard mailbox milik sendiri, IMAP, Rp0.", "Menunggu konfigurasi")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MultiAgentApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MultiAgentApp() {
    var tab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Beranda", "Agen", "Tugas", "Project")
    Scaffold(
        topBar = { TopAppBar(title = { Text("Multi Agent Hub") }) },
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = tab == index,
                        onClick = { tab = index },
                        icon = { Text(label.take(1), fontWeight = FontWeight.Bold) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            when (tab) {
                0 -> HomeScreen()
                1 -> AgentScreen()
                2 -> TaskScreen()
                else -> ProjectScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Text("Tempat berkumpulnya agen-agen AI", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    Text("Pusat koordinasi project Fariddudin & Muse di repository muse-projects. Ringan, data lokal, tanpa biaya.")
    Spacer(Modifier.height(16.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        SummaryCard("Agen", agents.size.toString(), Modifier.weight(1f))
        SummaryCard("Tugas", tasks.size.toString(), Modifier.weight(1f))
        SummaryCard("Project", projects.size.toString(), Modifier.weight(1f))
    }
    Spacer(Modifier.height(16.dp))
    Text("Aturan main", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Text("• Satu tugas satu agen, brief singkat dan lengkap.\n• Hasil berupa file tercatat, bukan klaim.\n• Publikasi dan biaya tetap persetujuan pemilik.\n• Biaya tambahan Rp0.")
}

@Composable
fun SummaryCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun AgentScreen() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(agents) { agent ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(agent.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(agent.role, style = MaterialTheme.typography.bodyMedium)
                    Text("Status: ${agent.status}", style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(4.dp))
                    Text(agent.note, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun TaskScreen() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(tasks) { task ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(task.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(task.project, style = MaterialTheme.typography.bodyMedium)
                    Text("Penanggung jawab: ${task.owner}", style = MaterialTheme.typography.bodySmall)
                    Text("Status: ${task.status}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun ProjectScreen() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(projects) { project ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(project.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(project.description, style = MaterialTheme.typography.bodyMedium)
                    Text("Status: ${project.status}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
