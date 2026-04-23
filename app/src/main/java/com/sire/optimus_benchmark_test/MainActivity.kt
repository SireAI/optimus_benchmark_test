package com.sire.optimus_benchmark_test

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalContext
import com.sire.optimus_benchmark_test.ui.theme.Optimus_benchmark_testTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Optimus_benchmark_testTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CashAppButtonScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CashAppButtonScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = {
                // Keep the demo interaction visible to the user instead of crashing the process.
                Toast.makeText(
                    context,
                    context.getString(R.string.cash_app_success_toast),
                    Toast.LENGTH_SHORT
                ).show()
            }
        ) {
            Text(text = stringResource(R.string.cash_app_button_label))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CashAppButtonScreenPreview() {
    Optimus_benchmark_testTheme {
        CashAppButtonScreen()
    }
}
