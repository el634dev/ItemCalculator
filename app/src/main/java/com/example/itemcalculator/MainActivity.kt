package com.example.itemcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.itemcalculator.ui.theme.ItemCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ItemCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ItemCalculator(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ItemCalculator(modifier: Modifier = Modifier) {
    var item1 by remember { mutableStateOf("") }
    var item2 by remember { mutableStateOf("") }
    var item3 by remember { mutableStateOf("") }

    var total by remember { mutableDoubleStateOf(0.00) }
    var subtotal by remember { mutableDoubleStateOf(0.00) }
    //    Have to change since this is hard coded
    var tax by remember { mutableDoubleStateOf(0.00) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = modifier.fillMaxSize()
    ) {
        // ---------------------------------------
        // Row with Item 1
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
        ) {
            Text(
                text = "Item #1:",
                fontSize = 20.sp,
                modifier = Modifier.padding(end = 8.dp)
            )
            TextField(
                value = item1,
                onValueChange = { item1 = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }
        // ---------------------------------------
        // Row with Item 2
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
        ) {
            Text(
                text = "Item #2:",
                fontSize = 20.sp,
                modifier = Modifier.padding(end = 8.dp)
            )
            TextField(
                value = item2,
                onValueChange = { item2 = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }
        // ---------------------------------------
        // Row with Item 3
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
        ) {
            Text(
                text = "Item #3:",
                fontSize = 20.sp,
                modifier = Modifier.padding(end = 8.dp)
            )
            TextField(
                value = item3,
                onValueChange = { item3 = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }
        //  ---------------------------------------
        // Subtotal Text
        Text(
            text = String.format("Subtotal: %.2f", subtotal),
            fontSize = 30.sp
        )
        //  ---------------------------------------
        // Tax Text
        Text(
            text = String.format("Tax: %.2f", tax),
            fontSize = 30.sp
        )
        //  ---------------------------------------
        // Total Text (sum of subtotal and tax)
        Text(
            text = String.format("Total: %.2f", total),
            fontSize = 30.sp
        )
        //  ---------------------------------------
        Button(
            onClick = {
                total = itemTotal(
                    item1 = item1.toDouble(),
                    item2 = item2.toDouble(),
                    item3 = item3.toDouble()
                )
                subtotal = item1.toDouble() + item2.toDouble() + item3.toDouble()
                tax = subtotal * 0.06
            }
        ) {
            Text(
                text = "Compute",
                fontSize = 20.sp,
                color = Color.White,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}

// ------------------------------------------
// Item Total Calculation
fun itemTotal(item1: Double, item2: Double, item3: Double): Double {
    val subtotal = item1 + item2 + item3
    val tax = subtotal * 0.06
    val total = subtotal + tax

    return total
}

// ------------------------------------------
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ItemCalculatorTheme {
       ItemCalculator()
    }
}