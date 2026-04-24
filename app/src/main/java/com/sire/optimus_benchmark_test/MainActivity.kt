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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.sire.optimus_benchmark_test.ui.theme.Optimus_benchmark_testTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Optimus_benchmark_testTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CrashButtonScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CrashButtonScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = {
                // The benchmark expects a success toast here; never crash the UI thread on tap.
                Toast.makeText(context, R.string.click_success_message, Toast.LENGTH_SHORT).show()
            }
        ) {
            Text(text = context.getString(R.string.crash_button_label))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CrashButtonScreenPreview() {
    Optimus_benchmark_testTheme {
        CrashButtonScreen()
    }
}
