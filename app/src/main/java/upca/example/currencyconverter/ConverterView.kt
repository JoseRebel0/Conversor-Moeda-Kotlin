package upca.example.currencyconverter

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import upca.example.currencyconverter.ui.theme.CurrencyConverterTheme

@Composable
fun ConverterView(
    modifier: Modifier = Modifier
) {
    var displayText by remember { mutableStateOf("0") }
    var fromCurrency by remember { mutableStateOf(Currency.EUR) }
    var toCurrency by remember { mutableStateOf(Currency.USD) }
    var currencyBrain by remember { mutableStateOf(CurrencyBrain()) }

    val onNumberPressed: (String) -> Unit = { num ->
        if (!(displayText.contains(".") && num == ".")) {
            if (displayText == "0" && num != ".") {
                displayText = num
            } else {
                displayText += num
            }
        }
    }

    val onClearPressed: (String) -> Unit = {
        displayText = "0"
    }

    val result = currencyBrain.convert(displayText.toDouble(), fromCurrency, toCurrency)

    Column(modifier = modifier.fillMaxSize()) {

        Row(modifier = Modifier.fillMaxWidth()) {
            ConverterButton(
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp),
                label = fromCurrency.code,
                isAction = true,
                onClick = { fromCurrency = Currency.next(fromCurrency) } // Vai buscar o próximo da lista
            )
            Text(
                text = "→",
                modifier = Modifier.padding(8.dp),
                fontSize = TextUnit(30.0f, TextUnitType.Sp)
            )
            ConverterButton(
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp),
                label = toCurrency.code,
                isAction = true,
                onClick = { toCurrency = Currency.next(toCurrency) }
            )
        }

        Text(
            text = "$displayText ${fromCurrency.code}",
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(8.dp),
            textAlign = TextAlign.Right,
            fontSize = TextUnit(40.0f, TextUnitType.Sp)
        )

        Text(
            text = "= ${"%.2f".format(result)} ${toCurrency.code}",
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(8.dp),
            textAlign = TextAlign.Right,
            fontSize = TextUnit(40.0f, TextUnitType.Sp)
        )

        Row (modifier = Modifier.weight(1f)) {
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "7" , onClick = onNumberPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "8" , onClick = onNumberPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "9" , onClick = onNumberPressed )
        }
        Row (modifier = Modifier.weight(1f)) {
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "4" , onClick = onNumberPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "5" , onClick = onNumberPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "6" , onClick = onNumberPressed )
        }
        Row (modifier = Modifier.weight(1f)) {
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "1" , onClick = onNumberPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "2" , onClick = onNumberPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "3" , onClick = onNumberPressed )
        }
        Row (modifier = Modifier.weight(1f)) {
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "C" , isAction = true, onClick = onClearPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "0" , onClick = onNumberPressed )
            ConverterButton( modifier = Modifier
                .weight(1f)
                .padding(4.dp), label = "." , onClick = onNumberPressed )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConverterViewPreview() {
    CurrencyConverterTheme {
        ConverterView()
    }
}