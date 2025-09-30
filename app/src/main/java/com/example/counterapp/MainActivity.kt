package com.example.counterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.example.counterapp.ui.theme.CounterAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val viewModel : CounterViewModel = viewModel()

            CounterAppTheme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CounterApp(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CounterApp(viewModel: CounterViewModel, modifier: Modifier){

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center // center everything inside the box
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally, // Align all child composables horizontally at the center of the Column
            verticalArrangement = Arrangement.Center // Align all child composables vertically at the center of the Column
        ) {
            Text(text = "Count : ${viewModel.count.value}")

            Spacer(modifier = Modifier.height(16.dp)) // space between text and buttons

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp) // Add equal spacing between each child of the row
            ) {
                Button(onClick = {
                    viewModel.increment()
                }
                ) {
                    Text("Increment")
                }

                Button(onClick = {
                    viewModel.decrement()
                }
                ) {
                    Text("Decrement")
                }
            }
        }
    }
}

