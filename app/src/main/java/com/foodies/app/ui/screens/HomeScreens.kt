package com.foodies.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.foodies.app.data.AuthRepository
import com.foodies.app.data.Restaurant
import com.foodies.app.data.SampleData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onOpen: (String) -> Unit, onLogout: () -> Unit) {
    var query by remember { mutableStateOf("") }
    var cuisine by remember { mutableStateOf<String?>(null) }
    val results = SampleData.restaurants.filter {
        (cuisine == null || it.cuisine == cuisine) && (query.isBlank() || it.name.contains(query.trim()) || it.cuisine.contains(query.trim()))
    }
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("أهلاً ${AuthRepository.currentUserName ?: ""}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black)
            TextButton(onClick = { AuthRepository.signOut(); onLogout() }) { Text("خروج") }
        }
        OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(), label = { Text("ابحث عن مطعم أو أكلة") }, singleLine = true)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item { FilterChip(selected = cuisine == null, onClick = { cuisine = null }, label = { Text("الكل") }) }
            items(SampleData.cuisines) { c ->
                FilterChip(selected = cuisine == c, onClick = { cuisine = if (cuisine == c) null else c }, label = { Text(c) })
            }
        }
        if (results.isEmpty()) Text("مفيش نتائج مطابقة", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(results, key = { it.id }) { RestaurantCard(it) { onOpen(it.id) } }
        }
    }
}

@Composable
private fun RestaurantCard(restaurant: Restaurant, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(restaurant.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${restaurant.cuisine} • ★ ${restaurant.rating} • ${restaurant.etaMinutes} دقيقة • توصيل ${restaurant.deliveryFee.toInt()} ج")
        }
    }
}

@Composable
fun RestaurantScreen(id: String, onBack: () -> Unit) {
    val restaurant = SampleData.restaurant(id)
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextButton(onClick = onBack) { Text("رجوع") }
        if (restaurant == null) { Text("المطعم غير موجود"); return@Column }
        Text(restaurant.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Black)
        Text("${restaurant.cuisine} • ★ ${restaurant.rating} • ${restaurant.etaMinutes} دقيقة")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(restaurant.menu, key = { it.id }) { item ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text(item.name, fontWeight = FontWeight.Bold)
                            Text(item.description, style = MaterialTheme.typography.bodySmall)
                        }
                        Text("${item.price.toInt()} ج", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
