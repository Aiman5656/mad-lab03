package com.example.statelab

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.math.ceil

@Composable
fun TipCalculatorScreen() {
    var billInput by remember { mutableStateOf("") }
    var tipInput by remember { mutableStateOf("15") }
    var roundUp by remember { mutableStateOf(false) }

    val billAmount = billInput.toDoubleOrNull() ?: 0.0
    val tipPercent = tipInput.toDoubleOrNull() ?: 0.0

    var tip = billAmount * (tipPercent / 100.0)
    if (roundUp) {
        tip = ceil(tip)
    }
    val total = billAmount + tip

    Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
        // Hoisting state down to the reusable form
        TipInputForm(
            billInput = billInput,
            onBillChange = { billInput = it },
            tipInput = tipInput,
            onTipChange = { tipInput = it },
            roundUp = roundUp,
            onRoundUpChange = { roundUp = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = String.format("Tip Amount: $%.2f", tip))
        Text(text = String.format("Total to Pay: $%.2f", total))
    }
}

@Composable
fun TipInputForm(
    billInput: String,
    onBillChange: (String) -> Unit,
    tipInput: String,
    onTipChange: (String) -> Unit,
    roundUp: Boolean,
    onRoundUpChange: (Boolean) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextField(
            value = billInput,
            onValueChange = { onBillChange(it) },
            label = { Text("Bill Amount") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = tipInput,
            onValueChange = onTipChange,
            label = { Text("Tip Percentage") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Round up tip?")
            Switch(checked = roundUp, onCheckedChange = onRoundUpChange)
        }
    }
}