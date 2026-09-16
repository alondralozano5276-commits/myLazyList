package udg.cuvalles.app.mylazylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import udg.cuvalles.app.mylazylist.ui.theme.MyLazyListTheme

val personas = arrayListOf<Data>(
    Data("Juan Perez", description = "Programador web", likes = 84),
    Data("Cielo Lozano", description = "Contador", likes = 56),
    Data("Julia Perez", description = "Pastelera", likes = 58),
    Data("Sabrina Vega", description = "Fotografar", likes = 47),
    Data("Uriel Lopez", description = "Urbanista", likes = 80),
    Data("Fernanda Martinez", description = "Abogada", likes = 90),
    Data("Casandra Acosta ", description = "Disenadora de modas ", likes = 69),
    Data("Kimberly Mendoza", description = "Psicologa", likes = 52),
    Data("Nahomi Alvarez", description = "Disenadora Grafica", likes = 85),
    Data("Adalid Davalos", description = "Vendedora ", likes = 54)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLazyListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        mycolum()
                    }
                }
            }
        }
    }
}

@Composable
fun mycolum(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxWidth()
    ) {
        items(personas) { item ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF2196F3) // Color azul para la Card
                ),
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(text = item.nombre,
                            color = Color.White
                    )
                    Text(text = item.description,
                            color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyLazyListTheme {
        mycolum()
    }
}