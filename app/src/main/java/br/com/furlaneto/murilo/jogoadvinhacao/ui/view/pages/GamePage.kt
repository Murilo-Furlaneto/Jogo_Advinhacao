package br.com.furlaneto.murilo.jogoadvinhacao.ui.view.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GamePage(onNavigateToResult: () -> Unit) {

    val secretNumber = remember { (1..100).random() }
    var guessText by remember { mutableStateOf("") }
    var hint by remember { mutableStateOf("") }

    Scaffold {
        innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Eu pensei em um número entre 1 e 100.\n\nTente adivinhar!",
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            OutlinedTextField(
                value = guessText,
                onValueChange = { guessText = it },
                label = { Text("Seu palpite") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(0.6f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = {
                val guess = guessText.toIntOrNull()
                if (guess != null) {
                    when {
                        guess < secretNumber -> hint = "O número é maior!"
                        guess > secretNumber -> hint = "O número é menor!"
                        else -> {
                            onNavigateToResult()
                        }
                    }
                    guessText = ""
                }
            }) {
                Text("Tentar")
            }

            Spacer(modifier = Modifier.height(40.dp))

            if (hint.isNotEmpty()) {
                Text(
                    text = hint,
                    fontSize = 18.sp
                )
            }
        }
    }
}
