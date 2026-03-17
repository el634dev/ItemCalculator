package com.example.itemcalculator


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel


class ItemViewModel : ViewModel() {
    var item1 by mutableStateOf("")
    var item2 by mutableStateOf("")
    var item3 by mutableStateOf("")

    var total by mutableDoubleStateOf(0.00)
    var subtotal by mutableDoubleStateOf(0.00)
    var tax by mutableDoubleStateOf(0.00)

//   Function could go here
}