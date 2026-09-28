package udg.cuvalles.app.mylazylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import udg.cuvalles.app.mylazylist.ui.theme.MyLazyListTheme

val personas = arrayListOf<Data>(
    Data(R.drawable.foto4, "Juan Perez", description = "Programador web", likes = 84),
    Data(R.drawable.foto10, "Cielo Lozano", description = "Contador", likes = 56),
    Data(R.drawable.foto1, "Julia Perez", description = "Pastelera", likes = 58),
    Data(R.drawable.foto6, "Sabrina Vega", description = "Fotografar", likes = 47),
    Data(R.drawable.foto9, "Uriel Lopez", description = "Urbanista", likes = 80),
    Data(R.drawable.foto3, "Fernanda Martinez", description = "Abogada", likes = 90),
    Data(R.drawable.foto5, "Casandra Acosta ", description = "Disenadora de modas ", likes = 69),
    Data(R.drawable.foto2, "Kimberly Mendoza", description = "Psicologa", likes = 52),
    Data(R.drawable.foto8, "Nahomi Alvarez", description = "Disenadora Grafica", likes = 85),
    Data(R.drawable.foto7, "Adalid Davalos", description = "Vendedora ", likes = 54)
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
    var selectedItemIndex by remember { mutableStateOf(-1) }

    LazyColumn(
        modifier = modifier.fillMaxWidth()
    ) {
        items(personas.indices.toList()) { index ->
            val item = personas[index]
            val isSelected = selectedItemIndex == index

            val backgroundColor by animateColorAsState(
                targetValue = if (isSelected) Color(0xFF4CAF50) else Color(0xFF2196F3),
                label = "CardColorAnimation"
            )

            val elevation by animateDpAsState(
                targetValue = if (isSelected) 12.dp else 4.dp,
                label = "CardElevationAnimation"
            )

            var isExpanded by remember { mutableStateOf(false) }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = backgroundColor
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = elevation),
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .fillMaxWidth()
                    .clickable {
                        selectedItemIndex = if (isSelected) -1 else index
                    }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop,
                            painter = painterResource(id = item.foto),
                            contentDescription = item.description
                        )
                        Spacer(modifier = Modifier.size(10.dp))
                        Text(text = item.nombre, color = Color.White)
                    }

                    Spacer(modifier = Modifier.size(10.dp))

                    Button(onClick = { isExpanded = !isExpanded }) {
                        Text(if (isExpanded) "Ocultar" else "Más...")
                    }

                    AnimatedVisibility(
                        visible = isExpanded,
                        enter = slideInVertically() + fadeIn(),
                        exit = slideOutVertically() + fadeOut()
                    ) {
                        Column(modifier = Modifier.padding(top = 8.dp)) {
                            Text(text = "Ocupación: ${item.description}", color = Color.White)
                            Text(text = "Likes: ${item.likes}", color = Color.White)
                        }
                    }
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