package com.example.myfirstcomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirstcomposeapp.ui.theme.MyFirstComposeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyFirstComposeAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                ) {
                    GreetingCardWithImage(
                        message = "Перший Android застосунок!",
                        from = "Створення інтерфейсу користувача"
                    )
                }
            }
        }
    }
}

// Лабораторна №1: Компонуємо текстові поля у вертикальний стовпчик (Column)
@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center, modifier = modifier.padding(24.dp)
    ) {
        Text(
            text = message, fontSize = 32.sp, lineHeight = 40.sp
        )
        Text(
            text = from,
            fontSize = 20.sp,
            modifier = Modifier
                .padding(top = 16.dp)
                .align(Alignment.End)
        )
    }
}

// Лабораторна №2: Накладаємо картинку на задній план за допомогою Box
@Composable
fun GreetingCardWithImage(message: String, from: String, modifier: Modifier = Modifier) {
    // Рядок нижче буде підкреслений червоним, поки ми не додамо картинку у папку drawable
    val image = painterResource(R.drawable.bg_card)

    Box(modifier = modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop, // Розтягує картинку на весь екран
            modifier = Modifier.fillMaxSize()
        )
        GreetingText(
            message = message, from = from, modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

// Прев'ю для відображення дизайну в самій Android Studio
@Preview(showBackground = true)
@Composable
fun BirthdayCardPreview() {
    MyFirstComposeAppTheme {
        GreetingCardWithImage(
            message = "Перший Android застосунок!", from = "Створення інтерфейсу користувача"
        )
    }
}