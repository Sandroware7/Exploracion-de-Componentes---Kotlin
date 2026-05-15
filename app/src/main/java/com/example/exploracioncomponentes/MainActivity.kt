package com.example.exploracioncomponentes


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Si no tienes el tema, usa MaterialTheme
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ExploracionComponentesApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploracionComponentesApp() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Contenedores", "Controles", "Más Controles")
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Exploración de Componentes - Kotlin") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {  // Cambiado de BottomNavigation a NavigationBar
                tabs.forEachIndexed { index, title ->
                    NavigationBarItem(  // Cambiado de BottomNavigationItem a NavigationBarItem
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(Icons.Default.List, contentDescription = title) },
                        label = { Text(title) }
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                0 -> ContenedoresLista()
                1 -> ControlesBasicos()
                2 -> MasControles(snackbarHostState, scope)
            }
        }
    }
}

// ==================== CONTENEDORES ====================
@Composable
fun ContenedoresLista() {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
        item { LazyColumnEjemplo() }
        item { LazyRowEjemplo() }
        item { GridEjemplo() }
        item { ConstraintLayoutEjemplo() }
        item { ScaffoldEjemplo() }
        item { SurfaceEjemplo() }
        item { ChipEjemplo() }
        item { FlowRowEjemplo() }
        item { FlowColumnEjemplo() }
    }
}

@Composable
fun LazyColumnEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                "📋 Lazy Column",
                style = MaterialTheme.typography.titleMedium
            )

            Column {
                repeat(5) { index ->
                    Text(
                        "Item $index",
                        modifier = Modifier.padding(4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun LazyRowEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🔄 Lazy Row", style = MaterialTheme.typography.titleMedium)
            LazyRow {
                items(5) { index ->
                    Surface(
                        modifier = Modifier.padding(4.dp).size(60.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("$index")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GridEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🔲 Grid", style = MaterialTheme.typography.titleMedium)
            LazyVerticalGrid(columns = GridCells.Fixed(3), modifier = Modifier.height(200.dp)) {
                items(6) { index ->
                    Surface(
                        modifier = Modifier.padding(4.dp).size(60.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("$index")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ConstraintLayoutEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📐 ConstraintLayout", style = MaterialTheme.typography.titleMedium)
            Text("Requiere dependencia: constraintlayout-compose", fontSize = MaterialTheme.typography.bodySmall.fontSize)
        }
    }
}

@Composable
fun ScaffoldEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🏗️ Scaffold", style = MaterialTheme.typography.titleMedium)
            Text("Ya implementado en la estructura principal")
        }
    }
}

@Composable
fun SurfaceEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Surface(
            modifier = Modifier.padding(16.dp),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.primary,
            tonalElevation = 4.dp
        ) {
            Text("Surface con elevación", modifier = Modifier.padding(16.dp), color = Color.White)
        }
    }
}

@Composable
fun ChipEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🏷️ Chip", style = MaterialTheme.typography.titleMedium)
            Row {
                AssistChip(onClick = {}, label = { Text("Chip 1") })
                Spacer(modifier = Modifier.width(8.dp))
                FilterChip(selected = true, onClick = {}, label = { Text("Filtro") })
            }
        }
    }
}

@Composable
fun FlowRowEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("〰️ Flow Row", style = MaterialTheme.typography.titleMedium)
            Text("Requiere dependencia: flowlayout")
        }
    }
}

@Composable
fun FlowColumnEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("⬇️ Flow Column", style = MaterialTheme.typography.titleMedium)
            Text("Requiere dependencia: flowlayout")
        }
    }
}

// ==================== CONTROLES BÁSICOS ====================
@Composable
fun ControlesBasicos() {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
        item { AlertDialogEjemplo() }
        item { CardEjemplo() }
        item { CheckboxEjemplo() }
        item { FloatingActionButtonEjemplo() }
        item { IconEjemplo() }
        item { ImageEjemplo() }
        item { ProgressBarEjemplo() }
        item { RadioButtonEjemplo() }
        item { SliderEjemplo() }
        item { SpacerEjemplo() }
        item { SwitchEjemplo() }
        item { TopAppBarEjemplo() }
    }
}

@Composable
fun AlertDialogEjemplo() {
    var openDialog by remember { mutableStateOf(false) }

    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("⚠️ AlertDialog", style = MaterialTheme.typography.titleMedium)
            Button(onClick = { openDialog = true }) {
                Text("Mostrar diálogo")
            }
        }
    }

    if (openDialog) {
        AlertDialog(
            onDismissRequest = { openDialog = false },
            title = { Text("Título") },
            text = { Text("Este es un AlertDialog") },
            confirmButton = { TextButton(onClick = { openDialog = false }) { Text("OK") } }
        )
    }
}

@Composable
fun CardEjemplo() {
    Card(
        modifier = Modifier.padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Text("Tarjeta de ejemplo", modifier = Modifier.padding(16.dp))
    }
}

@Composable
fun CheckboxEjemplo() {
    var checked by remember { mutableStateOf(false) }
    Card(modifier = Modifier.padding(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
            Checkbox(checked = checked, onCheckedChange = { checked = it })
            Spacer(modifier = Modifier.width(8.dp))
            Text("Checkbox: ${if (checked) "✓" else "✗"}")
        }
    }
}

@Composable
fun FloatingActionButtonEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
            Text("FAB", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.width(8.dp))
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
            Spacer(modifier = Modifier.width(8.dp))
            SmallFloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Edit, contentDescription = "Editar")
            }
        }
    }
}

@Composable
fun IconEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
            Text("Íconos: ", style = MaterialTheme.typography.titleMedium)
            Icon(Icons.Default.Favorite, contentDescription = "Favorito", tint = Color.Red)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Default.Home, contentDescription = "Inicio")
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Default.Settings, contentDescription = "Configuración")
        }
    }
}

@Composable
fun ImageEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🖼️ Image", style = MaterialTheme.typography.titleMedium)
            Image(
                painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                contentDescription = "Imagen de ejemplo",
                modifier = Modifier.size(100.dp)
            )
        }
    }
}

@Composable
fun ProgressBarEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("⏳ ProgressBar", style = MaterialTheme.typography.titleMedium)
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            CircularProgressIndicator(modifier = Modifier.size(40.dp))
        }
    }
}

@Composable
fun RadioButtonEjemplo() {
    var selectedOption by remember { mutableStateOf("Opción 1") }
    val options = listOf("Opción 1", "Opción 2")

    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🔘 RadioButton", style = MaterialTheme.typography.titleMedium)
            options.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedOption == option,
                        onClick = { selectedOption = option }
                    )
                    Text(option, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }
    }
}

@Composable
fun SliderEjemplo() {
    var sliderValue by remember { mutableStateOf(0.5f) }

    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🎚️ Slider: ${"%.1f".format(sliderValue)}", style = MaterialTheme.typography.titleMedium)
            Slider(value = sliderValue, onValueChange = { sliderValue = it })
        }
    }
}

@Composable
fun SpacerEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("↕️ Spacer", style = MaterialTheme.typography.titleMedium)
            Box(modifier = Modifier.size(50.dp).background(Color.Red))
            Spacer(modifier = Modifier.height(20.dp))
            Box(modifier = Modifier.size(50.dp).background(Color.Blue))
            Spacer(modifier = Modifier.width(10.dp))
            Box(modifier = Modifier.size(50.dp).background(Color.Green))
        }
    }
}

@Composable
fun SwitchEjemplo() {
    var isChecked by remember { mutableStateOf(false) }

    Card(modifier = Modifier.padding(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
            Text("Switch: ", style = MaterialTheme.typography.titleMedium)
            Switch(checked = isChecked, onCheckedChange = { isChecked = it })
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (isChecked) "ON" else "OFF")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarEjemplo() {
    Card(modifier = Modifier.padding(all = 8.dp)) {
        Column(modifier = Modifier.padding(all = 16.dp)) {
            Text(
                text = "📱 TopAppBar",
                style = MaterialTheme.typography.titleMedium
            )
            TopAppBar(
                title = { Text(text = "App Bar de ejemplo") },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Atrás"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}

// ==================== MÁS CONTROLES ====================
@Composable
fun MasControles(snackbarHostState: SnackbarHostState, scope: kotlinx.coroutines.CoroutineScope) {
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
        item { BottomNavigationEjemplo() }
        item { DialogEjemplo() }
        item { DividerEjemplo() }
        item { DropDownMenuEjemplo() }
        item { LazyVerticalGridEjemplo() }
        item { NavigationRailEjemplo() }
        item { OutlinedTextFieldEjemplo() }
        item { PagerEjemplo() }
        item { SnackbarEjemplo(snackbarHostState, scope) }
        item { TabRowEjemplo() }
        item { TooltipEjemplo() }
    }
}

@Composable
fun BottomNavigationEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🧭 NavigationBar", style = MaterialTheme.typography.titleMedium)  // Cambiado título
            NavigationBar {  // Usando NavigationBar
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Configuración") }
                )
            }
        }
    }
}

@Composable
fun DialogEjemplo() {
    var showDialog by remember { mutableStateOf(false) }

    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🪟 Dialog", style = MaterialTheme.typography.titleMedium)
            Button(onClick = { showDialog = true }) {
                Text("Abrir diálogo")
            }
        }
    }

    if (showDialog) {
        Dialog(onDismissRequest = { showDialog = false }) {
            Surface(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Diálogo personalizado")
                    Button(onClick = { showDialog = false }) { Text("Cerrar") }
                }
            }
        }
    }
}

@Composable
fun DividerEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📏 Divider", style = MaterialTheme.typography.titleMedium)
            Text("Arriba")
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Abajo")
        }
    }
}

@Composable
fun DropDownMenuEjemplo() {
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Opción 1") }

    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📋 DropDownMenu", style = MaterialTheme.typography.titleMedium)
            Box {
                Button(onClick = { expanded = true }) { Text(selectedText) }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Opción 1") },
                        onClick = { selectedText = "Opción 1"; expanded = false }
                    )
                    DropdownMenuItem(
                        text = { Text("Opción 2") },
                        onClick = { selectedText = "Opción 2"; expanded = false }
                    )
                }
            }
        }
    }
}

@Composable
fun LazyVerticalGridEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🔳 LazyVerticalGrid", style = MaterialTheme.typography.titleMedium)
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(120.dp)
            ) {
                items(4) { index ->
                    Surface(
                        modifier = Modifier.padding(4.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text("Item $index", modifier = Modifier.padding(8.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationRailEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🚆 NavigationRail", style = MaterialTheme.typography.titleMedium)
            NavigationRail(modifier = Modifier.height(200.dp)) {
                NavigationRailItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") }
                )
                NavigationRailItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") }
                )
            }
        }
    }
}

@Composable
fun OutlinedTextFieldEjemplo() {
    var text by remember { mutableStateOf("") }

    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📝 OutlinedTextField", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("Escribe algo") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun PagerEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📄 Pager", style = MaterialTheme.typography.titleMedium)
            Text("Requiere dependencia: accompanist-pager")
        }
    }
}

@Composable
fun SnackbarEjemplo(snackbarHostState: SnackbarHostState, scope: kotlinx.coroutines.CoroutineScope) {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("🍞 Snackbar", style = MaterialTheme.typography.titleMedium)
            Button(onClick = {
                scope.launch {
                    snackbarHostState.showSnackbar("Este es un Snackbar")
                }
            }) {
                Text("Mostrar Snackbar")
            }
        }
    }
}

@Composable
fun TabRowEjemplo() {
    var tabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Tab 1", "Tab 2")

    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📑 TabRow", style = MaterialTheme.typography.titleMedium)
            TabRow(selectedTabIndex = tabIndex) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = tabIndex == index,
                        onClick = { tabIndex = index },
                        text = { Text(title) }
                    )
                }
            }
        }
    }
}

@Composable
fun TooltipEjemplo() {
    Card(modifier = Modifier.padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("💡 Tooltip", style = MaterialTheme.typography.titleMedium)
            IconButton(onClick = {}) {
                Icon(Icons.Default.Info, contentDescription = "Información")
            }
            Text("Mantén presionado para ver tooltip (API 26+)")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewExploracionComponentesApp() {
    MaterialTheme {
        ExploracionComponentesApp()
    }
}

