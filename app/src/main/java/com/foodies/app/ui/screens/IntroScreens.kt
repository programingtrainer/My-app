package com.foodies.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onDone: () -> Unit) {
    LaunchedEffect(Unit) { delay(1200); onDone() }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Foodies", style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Black,
            color = MaterialTheme.colorScheme.primary)
    }
}

private val pages = listOf(
    "اختار من مئات المطاعم" to "برجر، بيتزا، مشويات وأكتر، كله في مكان واحد.",
    "توصيل سريع" to "تابع طلبك لحظة بلحظة لحد باب البيت.",
    "عروض كل يوم" to "خصومات وعروض مخصوصة ليك."
)

@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    var page by remember { mutableIntStateOf(0) }
    val (title, body) = pages[page]
    Column(
        Modifier.fillMaxSize().padding(28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
        Text(body, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
        Text("${page + 1} / ${pages.size}", color = MaterialTheme.colorScheme.primary)
        Button(
            onClick = { if (page < pages.lastIndex) page++ else onFinish() },
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) { Text(if (page < pages.lastIndex) "التالي" else "ابدأ الآن", fontWeight = FontWeight.Bold) }
    }
}
