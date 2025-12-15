package com.example.liste

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.liste.ui.theme.ListeTheme

data class ListItemData(val image: ImageVector, val description: String)

private val people = listOf(
    ListItemData(Icons.Default.Person, "John KAUMBA"),
    ListItemData(Icons.Default.Person, "Jonathan Boligenga"),
    ListItemData(Icons.Default.Person, "Lucien Kanani"),
    ListItemData(Icons.Default.Person, "Paisible Augustin"),
    ListItemData(Icons.Default.Person, "Sarah Bope"),
    ListItemData(Icons.Default.Person, "Mike Beya"),
    ListItemData(Icons.Default.Person, "Ruth kabeya"),
    ListItemData(Icons.Default.Person, "Eliza Elizée")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.White // Set background to white
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = "LISTE",
                            style = MaterialTheme.typography.headlineLarge,
                            modifier = Modifier
                                .padding(vertical = 16.dp)
                                .align(Alignment.CenterHorizontally)
                        )
                        ItemList(items = people)
                    }
                }
            }
        }
    }
}

@Composable
fun ListItem(item: ListItemData, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            imageVector = item.image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
        )
        Column(modifier = Modifier.padding(start = 8.dp)) {
            Text(text = item.description, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun ItemList(modifier: Modifier = Modifier, items: List<ListItemData>) {
    LazyColumn(modifier = modifier) {
        items(items) { item ->
            ListItem(item = item)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ListeTheme {
        Column {
            Text(
                text = "LISTE",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .align(Alignment.CenterHorizontally)
            )
            ItemList(items = people)
        }
    }
}
