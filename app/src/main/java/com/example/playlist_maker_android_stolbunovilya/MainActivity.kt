package com.example.playlist_maker_android_stolbunovilya

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF3772E7)) // Синий фон из макета
    ) {
        // Верхняя панель с заголовком
        Text(
            text = "Playlist Maker",
            color = Color.White,
            fontSize = 22.sp,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 16.dp)
        )

        // Белая область со скругленными верхними углами
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 8.dp) // Небольшой отступ сверху, как в макете
            ) {
                // Кнопка Поиск
                MenuItem(
                    icon = Icons.Default.Search,
                    title = "Поиск",
                    onClick = {
                        // ЗАДАЧА 1: Toast.makeText(context, "Нажата кнопка \"Поиск\"", Toast.LENGTH_SHORT).show()
                        // ЗАДАЧА 2: Переход на экран поиска
                        val intent = Intent(context, SearchActivity::class.java)
                        context.startActivity(intent)
                    }
                )

                // Кнопка Плейлисты
                MenuItem(
                    icon = Icons.AutoMirrored.Filled.QueueMusic,
                    title = "Плейлисты",
                    onClick = {
                        // ЗАДАЧА 1: Toast.makeText(context, "Нажата кнопка \"Плейлисты\"", Toast.LENGTH_SHORT).show()
                        // ЗАДАЧА 2: Экрана пока нет, поэтому ничего не делаем
                    }
                )

                // Кнопка Избранное
                MenuItem(
                    icon = Icons.Default.FavoriteBorder,
                    title = "Избранное",
                    onClick = {
                        // ЗАДАЧА 1: Toast.makeText(context, "Нажата кнопка \"Избранное\"", Toast.LENGTH_SHORT).show()
                        // ЗАДАЧА 2: Экрана пока нет, поэтому ничего не делаем
                    }
                )

                // Кнопка Настройки
                MenuItem(
                    icon = Icons.Default.Settings,
                    title = "Настройки",
                    onClick = {
                        // ЗАДАЧА 1: Toast.makeText(context, "Нажата кнопка \"Настройки\"", Toast.LENGTH_SHORT).show()
                        // ЗАДАЧА 2: Переход на экран настроек
                        val intent = Intent(context, SettingsActivity::class.java)
                        context.startActivity(intent)
                    }
                )
            }
        }
    }
}

// Переиспользуемый компонент для пункта меню
@Composable
fun MenuItem(icon: ImageVector, title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(66.dp) // Высота строки из SVG
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = Color(0xFF1A1B22), // Цвет иконок из макета
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp)) // Отступ между иконкой и текстом
        Text(
            text = title,
            color = Color(0xFF1A1B22), // Цвет текста из макета
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFFAEAFB4), // Цвет стрелочки из макета
            modifier = Modifier.size(24.dp)
        )
    }
}