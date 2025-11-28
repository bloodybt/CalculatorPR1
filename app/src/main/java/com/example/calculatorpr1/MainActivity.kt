package com.example.calculatorpr1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculatorpr1.math.FormState
import com.example.calculatorpr1.math.FormState2
import com.example.calculatorpr1.math.calculate
import com.example.calculatorpr1.math.calculate2

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Calc() {
    CalculatorTheme()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorTheme() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        if (selectedTab == 0) "PW1.1 Calculator" else "PW1.2 Calculator",
                        fontSize = 22.sp
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Check, contentDescription = null) },
                    label = { Text("Calculator 1") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.ArrowDropDown, contentDescription = null) },
                    label = { Text("Calculator 2") }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (selectedTab == 0) CalculatorScreen1()
            else CalculatorScreen2()
        }
    }
}

@Composable
fun CalculatorScreen1() {
    val formState = remember { mutableStateOf(FormState()) }
    var result by remember { mutableStateOf("") }

    CalculatorForm(
        inputs = listOf(
            Triple("Hᴾ%", formState.value.valueHP.value) { formState.value.valueHP.value = it },
            Triple("Cᴾ%", formState.value.valueCP.value) { formState.value.valueCP.value = it },
            Triple("Sᴾ%", formState.value.valueSP.value) { formState.value.valueSP.value = it },
            Triple("Nᴾ%", formState.value.valueNP.value) { formState.value.valueNP.value = it },
            Triple("Oᴾ%", formState.value.valueOP.value) { formState.value.valueOP.value = it },
            Triple("Wᴾ%", formState.value.valueWP.value) { formState.value.valueWP.value = it },
            Triple("Aᴾ%", formState.value.valueAP.value) { formState.value.valueAP.value = it }
        ),
        onCalculate = { result = calculate(formState.value) },
        result = result
    )
}

@Composable
fun CalculatorScreen2() {
    val formState = remember { mutableStateOf(FormState2()) }
    var result by remember { mutableStateOf("") }

    CalculatorForm(
        inputs = listOf(
            Triple("Hᴳ%", formState.value.valueHG.value) { formState.value.valueHG.value = it },
            Triple("Cᴳ%", formState.value.valueCG.value) { formState.value.valueCG.value = it },
            Triple("Sᴳ%", formState.value.valueSG.value) { formState.value.valueSG.value = it },
            Triple("Oᴳ%", formState.value.valueOG.value) { formState.value.valueOG.value = it },
            Triple("Wᴳ%", formState.value.valueWG.value) { formState.value.valueWG.value = it },
            Triple("Aᴳ%", formState.value.valueAG.value) { formState.value.valueAG.value = it },
            Triple("Qᵢ (МДж/кг)", formState.value.valueQI.value) { formState.value.valueQI.value = it },
            Triple("Vᴳ (МДж/кг)", formState.value.valueVG.value) { formState.value.valueVG.value = it }
        ),
        onCalculate = { result = calculate2(formState.value) },
        result = result
    )
}

@Composable
fun CalculatorForm(
    inputs: List<Triple<String, String, (String) -> Unit>>,
    onCalculate: () -> Unit,
    result: String
) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        inputs.forEach { (label, value, onChange) ->
            OutlinedTextField(
                value = value,
                onValueChange = onChange,
                label = { Text(label) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
        }

        Button(
            onClick = onCalculate,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Calculate", fontSize = 18.sp)
        }

        if (result.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Text(
                    text = "Result:\n$result",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
