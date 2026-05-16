package com.yourapp.converter.ui.compose

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.yourapp.converter.utils.UnitConversionHelper

@Composable
fun BaseUnitsComposeScreen(
    viewModel: androidx.lifecycle.ViewModel? = null,
) {
    val categories = mapOf(
        "Length" to listOf("Meter", "Kilometer", "Centimeter", "Millimeter", "Mile", "Yard", "Foot", "Inch"),
        "Weight" to listOf("Kilogram", "Gram", "Milligram", "Pound", "Ounce", "Ton"),
        "Temperature" to listOf("Celsius", "Fahrenheit", "Kelvin"),
        "Area" to listOf("Square Meter", "Square Kilometer", "Square Centimeter", "Square Mile", "Square Yard", "Square Foot", "Hectare", "Acre")
    )

    var selectedCategory by remember { mutableStateOf("Length") }
    var selectedUnit by remember { mutableStateOf("Meter") }
    var inputValue by remember { mutableStateOf("") }
    var results by remember { mutableStateOf<List<UnitConversionHelper.ConversionResult>>(emptyList()) }

    LaunchedEffect(inputValue, selectedUnit, selectedCategory) {
        if (inputValue.isNotEmpty()) {
            try {
                val value = inputValue.toDouble()
                val units = categories[selectedCategory] ?: emptyList()
                val resultList = units.map { unit ->
                    val convertedValue = when (selectedCategory) {
                        "Length" -> UnitConversionHelper.convertLength(value, selectedUnit, unit)
                        "Weight" -> UnitConversionHelper.convertWeight(value, selectedUnit, unit)
                        "Temperature" -> UnitConversionHelper.convertTemperature(value, selectedUnit, unit)
                        "Area" -> UnitConversionHelper.convertArea(value, selectedUnit, unit)
                        else -> value
                    }
                    UnitConversionHelper.ConversionResult(
                        unit = unit,
                        symbol = UnitConversionHelper.getUnitSymbol(unit),
                        value = convertedValue
                    )
                }
                results = resultList
            } catch (e: Exception) {
                results = emptyList()
            }
        } else {
            results = emptyList()
        }
    }

    val gradientBrush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF5B5FFF),
            Color(0xFF00BCD4)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBFE))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        CategoryCard(
            categories = categories.keys.toList(),
            selectedCategory = selectedCategory,
            onCategorySelected = {
                selectedCategory = it
                selectedUnit = categories[it]?.firstOrNull() ?: ""
                inputValue = ""
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        InputCard(
            selectedCategory = selectedCategory,
            categories = categories,
            selectedUnit = selectedUnit,
            onUnitSelected = { selectedUnit = it },
            inputValue = inputValue,
            onInputChanged = { inputValue = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (results.isNotEmpty()) {
            Text(
                text = "Results",
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF5B5FFF),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            results.forEach { result ->
                ResultCard(result = result, modifier = Modifier.padding(bottom = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun CategoryCard(
    categories: List<String>,
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = "Select Category",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF5B5FFF),
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // ✅ FIX: Ganti Box → Row dengan horizontalArrangement = SpaceBetween
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFFAFBFF))
                    .clickable { expanded = !expanded }
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedCategory,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color(0xFF1A1A1A)
                )
                Icon(
                    Icons.Filled.ArrowDropDown,
                    contentDescription = null,
                    tint = Color(0xFF5B5FFF)
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                categories.forEach { category ->
                    Text(
                        text = category,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onCategorySelected(category)
                                expanded = false
                            }
                            .padding(8.dp),
                        color = if (category == selectedCategory) Color(0xFF5B5FFF) else Color(0xFF1A1A1A)
                    )
                }
            }
        }
    }
}

@Composable
private fun InputCard(
    selectedCategory: String,
    categories: Map<String, List<String>>,
    selectedUnit: String,
    onUnitSelected: (String) -> Unit,
    inputValue: String,
    onInputChanged: (String) -> Unit
) {
    var unitExpanded by remember { mutableStateOf(false) }
    val units = categories[selectedCategory] ?: emptyList()

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = "Input",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF5B5FFF),
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "From Unit",
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF616161)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ✅ FIX: Ganti Box → Row dengan horizontalArrangement = SpaceBetween
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFFAFBFF))
                    .clickable { unitExpanded = !unitExpanded }
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedUnit,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1A1A1A)
                )
                Icon(
                    Icons.Filled.ArrowDropDown,
                    contentDescription = null,
                    tint = Color(0xFF5B5FFF)
                )
            }

            if (unitExpanded) {
                Spacer(modifier = Modifier.height(8.dp))
                units.forEach { unit ->
                    Text(
                        text = unit,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onUnitSelected(unit)
                                unitExpanded = false
                            }
                            .padding(8.dp),
                        color = if (unit == selectedUnit) Color(0xFF5B5FFF) else Color(0xFF1A1A1A)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = inputValue,
                onValueChange = onInputChanged,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Enter value", color = Color(0xFF9E9E9E)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF5B5FFF),
                    unfocusedBorderColor = Color(0xFFBDBDBD)
                )
            )
        }
    }
}

@Composable
private fun ResultCard(result: UnitConversionHelper.ConversionResult, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F7FF)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = result.unit,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1A1A1A),
                    fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold
                )
                Text(
                    text = result.symbol,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF616161)
                )
            }
            Text(
                text = String.format(java.util.Locale.getDefault(), "%.4f", result.value),
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF5B5FFF),
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        }
    }
}