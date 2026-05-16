package com.yourapp.converter.ui.compose

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color          // ✅ Hanya satu import Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

// ✅ DIHAPUS: import Color yang duplikat & import Arrangement (sudah ada dari layout.*)

@Composable
fun CurrencyComposeScreen() {
    val currencies = listOf("USD", "EUR", "GBP", "JPY", "INR", "CAD", "AUD", "CHF")

    var selectedFromCurrency by remember { mutableStateOf("USD") }
    var selectedToCurrency by remember { mutableStateOf("EUR") }
    var inputAmount by remember { mutableStateOf("") }
    var outputAmount by remember { mutableStateOf("") }
    var lastUpdated by remember { mutableStateOf<Long?>(null) }

    val exchangeRates = mapOf(
        "USD" to 1.0,
        "EUR" to 0.92,
        "GBP" to 0.79,
        "JPY" to 149.50,
        "INR" to 83.12,
        "CAD" to 1.36,
        "AUD" to 1.52,
        "CHF" to 0.88
    )

    LaunchedEffect(inputAmount, selectedFromCurrency, selectedToCurrency) {
        if (inputAmount.isNotEmpty()) {
            try {
                val amount = inputAmount.toDouble()
                val fromRate = exchangeRates[selectedFromCurrency] ?: 1.0
                val toRate = exchangeRates[selectedToCurrency] ?: 1.0
                val result = (amount / fromRate) * toRate
                outputAmount = String.format(Locale.getDefault(), "%.4f", result)
                lastUpdated = System.currentTimeMillis()
            } catch (e: Exception) {
                outputAmount = ""
            }
        } else {
            outputAmount = ""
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
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(gradientBrush),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Currency Converter",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Real-time exchange rates",
                    fontSize = 12.sp,
                    color = Color(0xFFE0E0FF),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            CurrencyInputSection(
                label = "",
                selectedCurrency = selectedFromCurrency,
                currencies = currencies,
                onCurrencySelected = { selectedFromCurrency = it },
                amount = inputAmount,
                onAmountChanged = { inputAmount = it },
                isFrom = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF5B5FFF))
                    .clickable {
                        val temp = selectedFromCurrency
                        selectedFromCurrency = selectedToCurrency
                        selectedToCurrency = temp
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.SwapVert,
                    contentDescription = "Swap currencies",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            CurrencyInputSection(
                label = "",
                selectedCurrency = selectedToCurrency,
                currencies = currencies,
                onCurrencySelected = { selectedToCurrency = it },
                amount = outputAmount,
                onAmountChanged = {},
                isFrom = false
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BCD4))
            ) {
                Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Copy", fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (lastUpdated != null) {
                val format = SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault())
                val dateString = format.format(Date(lastUpdated!!))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F7FF))
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Info, contentDescription = null, tint = Color(0xFF5B5FFF), modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Last Updated: $dateString", fontSize = 12.sp, color = Color(0xFF616161))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun CurrencyInputSection(
    label: String,
    selectedCurrency: String,
    currencies: List<String>,
    onCurrencySelected: (String) -> Unit,
    amount: String,
    onAmountChanged: (String) -> Unit,
    isFrom: Boolean
) {
    var currencyExpanded by remember { mutableStateOf(false) }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth().animateContentSize(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(20.dp)
        ) {
            Text(text = label, style = MaterialTheme.typography.labelMedium, color = Color(0xFF616161))

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // ✅ FIX: Ganti Box(contentAlignment = Alignment.SpaceBetween) → Row
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFAFBFF))
                        .clickable { currencyExpanded = !currencyExpanded }
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,   // ✅ Fix
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = selectedCurrency,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF1A1A1A),
                        fontWeight = FontWeight.SemiBold
                    )
                    Icon(Icons.Filled.ArrowDropDown, contentDescription = null, tint = Color(0xFF5B5FFF))
                }

                if (isFrom) {
                    OutlinedTextField(
                        value = amount,
                        onValueChange = onAmountChanged,
                        modifier = Modifier.weight(1f).height(48.dp),
                        placeholder = { Text("0.00", fontSize = 12.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF5B5FFF),
                            unfocusedBorderColor = Color(0xFFBDBDBD)
                        ),
                        textStyle = MaterialTheme.typography.bodyMedium
                    )
                } else {
                    Card(
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFAFBFF))
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(12.dp),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            Text(
                                text = amount,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1A1A1A),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            if (currencyExpanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFF5F7FF))
                        .padding(8.dp)
                ) {
                    currencies.forEach { currency ->
                        Text(
                            text = currency,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onCurrencySelected(currency)
                                    currencyExpanded = false
                                }
                                .padding(8.dp),
                            color = if (currency == selectedCurrency) Color(0xFF5B5FFF) else Color(0xFF1A1A1A)
                        )
                    }
                }
            }
        }
    }
}