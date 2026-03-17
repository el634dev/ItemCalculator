package com.example.itemcalculator

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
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
fun ItemCalculator(modifier: Modifier = Modifier, itemViewModel: ItemViewModel = viewModel()){
    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT) {
        ItemCalculatorColumn(modifier, itemViewModel)
    } else {
        ItemLandscape(modifier, itemViewModel)
    }
}

@Composable
fun ItemCalculatorColumn(modifier: Modifier, itemViewModel: ItemViewModel) {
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
                value = itemViewModel.item1,
                onValueChange = { itemViewModel.item1 = it },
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
                value = itemViewModel.item2,
                onValueChange = { itemViewModel.item2 = it },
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
                value = itemViewModel.item3,
                onValueChange = { itemViewModel.item3 = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }
        //  ---------------------------------------
        // Subtotal Text
        Text(
            text = String.format("Subtotal: %.2f", itemViewModel.subtotal),
            fontSize = 30.sp
        )
        //  ---------------------------------------
        // Tax Text
        Text(
            text = String.format("Tax: %.2f", itemViewModel.tax),
            fontSize = 30.sp
        )
        //  ---------------------------------------
        // Total Text (sum of subtotal and tax)
        Text(
            text = String.format("Total: %.2f", itemViewModel.total),
            fontSize = 30.sp
        )
        //  ---------------------------------------
        Button(
            onClick = {
                itemViewModel.total = itemTotal(
                    item1 = itemViewModel.item1.toDouble(),
                    item2 = itemViewModel.item2.toDouble(),
                    item3 = itemViewModel.item3.toDouble()
                )
                itemViewModel.subtotal = itemViewModel.item1.toDouble() + itemViewModel.item2.toDouble() + itemViewModel.item3.toDouble()
                itemViewModel.tax = itemViewModel.subtotal * 0.06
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

@Composable
fun ItemLandscape(modifier: Modifier, itemViewModel: ItemViewModel){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.SpaceEvenly,
            modifier = modifier.padding(start = 14.dp)
        ) {
            Text(
                text = "Item #1:",
                fontSize = 20.sp,
            )
            TextField(
                value = itemViewModel.item1,
                onValueChange = { itemViewModel.item1 = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.padding(bottom = 12.dp)
            )
            // ---------------------------------------
            // Item 2
            Text(
                text = "Item #2:",
                fontSize = 20.sp,
            )
            TextField(
                value = itemViewModel.item2,
                onValueChange = { itemViewModel.item2 = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.padding(bottom = 12.dp)
            )
            // ---------------------------------------
            // Item 3
            Text(
                text = "Item #3:",
                fontSize = 20.sp,
            )
            TextField(
                value = itemViewModel.item3,
                onValueChange = { itemViewModel.item3 = it },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }
    }
    //    ------------------------------------------------
    //    Row 2
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = modifier
        ) {
            //  ---------------------------------------
            // Subtotal Text
            Text(
                text = String.format("Subtotal: %.2f", itemViewModel.subtotal),
                fontSize = 30.sp,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            //  ---------------------------------------
            // Tax Text
            Text(
                text = String.format("Tax: %.2f", itemViewModel.tax),
                fontSize = 30.sp,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            //  ---------------------------------------
            // Total Text (sum of subtotal and tax)
            Text(
                text = String.format("Total: %.2f", itemViewModel.total),
                fontSize = 30.sp,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            //  ---------------------------------------
            Button(
                onClick = {
                    itemViewModel.total = itemTotal(
                        item1 = itemViewModel.item1.toDouble(),
                        item2 = itemViewModel.item2.toDouble(),
                        item3 = itemViewModel.item3.toDouble()
                    )
                    itemViewModel.subtotal = itemViewModel.item1.toDouble() + itemViewModel.item2.toDouble() + itemViewModel.item3.toDouble()
                    itemViewModel.tax = itemViewModel.subtotal * 0.06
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