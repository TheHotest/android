package com.example.myapplication

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                RegistrationForm()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationForm() {
    val context = LocalContext.current   // ✅ исправлено

    var fio by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Мужской") }
    val courses = listOf("1 курс", "2 курс", "3 курс", "4 курс")
    var expanded by remember { mutableStateOf(false) }
    var selectedCourse by remember { mutableStateOf(courses[0]) }
    var difficulty by remember { mutableStateOf(0f) }
    var birthDate by remember { mutableStateOf("") }
    var zodiac by remember { mutableStateOf<Int?>(null) }
    var result by remember { mutableStateOf("") }

    val calendar = Calendar.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // ФИО
        OutlinedTextField(
            value = fio,
            onValueChange = { fio = it },
            label = { Text("ФИО") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )

        // Пол
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = gender == "Мужской",
                onClick = { gender = "Мужской" }
            )
            Text("Мужской")
            Spacer(Modifier.width(16.dp))
            RadioButton(
                selected = gender == "Женский",
                onClick = { gender = "Женский" }
            )
            Text("Женский")
        }

        // Курс
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedCourse,
                onValueChange = {},
                readOnly = true,
                label = { Text("Курс") },
                trailingIcon = {
                    Icon(Icons.Filled.ArrowDropDown, null)
                },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                courses.forEach { course ->
                    DropdownMenuItem(
                        text = { Text(course) },
                        onClick = {
                            selectedCourse = course
                            expanded = false
                        }
                    )
                }
            }
        }

        // Уровень сложности
        Column {
            Text("Сложность: ${difficulty.toInt()}")
            Slider(
                value = difficulty,
                onValueChange = { difficulty = it },
                valueRange = 0f..10f
            )
        }

        // Дата рождения
        Button(onClick = {
            DatePickerDialog(
                context,
                { _, year, month, day ->
                    birthDate = "$day.${month + 1}.$year"
                    zodiac = getZodiac(month + 1, day)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }) {
            Text(if (birthDate.isEmpty()) "Выбрать дату рождения" else "Дата: $birthDate")
        }

        // Кнопка регистрации
        Button(
            onClick = {
                result = "ФИО: $fio\nПол: $gender\nКурс: $selectedCourse\n" +
                        "Сложность: ${difficulty.toInt()}\nДата рождения: $birthDate"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Зарегистрировать")
        }

        // Результат
        if (result.isNotEmpty()) {
            Text(result)
        }

        // Знак зодиака
        zodiac?.let {
            Spacer(Modifier.height(16.dp))
            Image(
                painter = painterResource(id = it),
                contentDescription = "Знак зодиака",
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }
    }
}

// Функция для вычисления знака зодиака
fun getZodiac(month: Int, day: Int): Int {
    return when {
        (month == 3 && day >= 21) || (month == 4 && day <= 19) -> R.drawable.aries
        (month == 4 && day >= 20) || (month == 5 && day <= 20) -> R.drawable.aries
        (month == 5 && day >= 21) || (month == 6 && day <= 20) -> R.drawable.aries
        (month == 6 && day >= 21) || (month == 7 && day <= 22) -> R.drawable.aries
        (month == 7 && day >= 23) || (month == 8 && day <= 22) -> R.drawable.aries
        (month == 8 && day >= 23) || (month == 9 && day <= 22) -> R.drawable.aries
        (month == 9 && day >= 23) || (month == 10 && day <= 22) -> R.drawable.aries
        (month == 10 && day >= 23) || (month == 11 && day <= 21) -> R.drawable.aries
        (month == 11 && day >= 22) || (month == 12 && day <= 21) -> R.drawable.aries
        (month == 12 && day >= 22) || (month == 1 && day <= 19) -> R.drawable.aries
        (month == 1 && day >= 20) || (month == 2 && day <= 18) -> R.drawable.aries
        else -> R.drawable.aries
    }
}