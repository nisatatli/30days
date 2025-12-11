package com.example.thirtydaysrecipes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.thirtydaysrecipes.ui.theme.ThirtyDaysRecipesTheme
import androidx.compose.material3.CardDefaults
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThirtyDaysRecipesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(
                        contentPadding = PaddingValues(vertical = 16.dp, horizontal = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp), // Kartlar arası boşluk
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFFFF3E0)) // Hafif pastel krem
                    )
                    {
                        items(recipeList) { recipe ->
                            RecipeCard(recipe = recipe)
                        }
                    }
                }
            }
        }
    }
}

// Data Model
data class Recipe(
    val day: String,
    val title: String,
    val description: String,
    val imageRes: Int
)

// 30 Günlük Tarif Listesi (res/drawable’a ekle)
val recipeList = listOf(
    Recipe("Day 1", "Easy Pancakes", "Mix flour, eggs, milk. Cook on pan.", R.drawable.pancakes),
    Recipe("Day 2", "Scrambled Eggs", "Beat eggs with salt and pepper. Cook in butter until fluffy.", R.drawable.scrambledeggs),
    Recipe("Day 3", "Avocado Toast", "Mash avocado, spread on toast, add salt and pepper.", R.drawable.avocadotoast),
)

// RecipeCard Composable
@Composable
fun RecipeCard(recipe: Recipe) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Color(0xFFFFF8E1))
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = recipe.imageRes),
                contentDescription = recipe.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                recipe.day,
                style = MaterialTheme.typography.labelSmall.copy(color = Color(0xFF6D4C41))
            )
            Text(
                recipe.title,
                style = MaterialTheme.typography.titleMedium.copy(color = Color(0xFF3E2723))
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                recipe.description,
                style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFF5D4037))
            )
        }
    }

}

// Preview
@Preview(showBackground = true)
@Composable
fun RecipeCardPreview() {
    ThirtyDaysRecipesTheme {
        RecipeCard(
            recipe = Recipe(
                "Day 1",
                "Easy Pancakes",
                "Mix flour, eggs, milk. Cook on pan.",
                R.drawable.pancakes
            )
        )
    }
}


