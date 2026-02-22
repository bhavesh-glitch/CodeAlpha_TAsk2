package com.example.randomquoteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.randomquoteapp.ui.theme.RandomQuoteAppTheme

/**
 * Main (and only) Activity for the Random Quote Generator.
 *
 * Delegates all UI rendering to Jetpack Compose via [QuoteScreen].
 * The [QuoteViewModel] is scoped to this Activity so state survives recomposition.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RandomQuoteAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // ViewModel is provided by the Compose runtime and survives rotation
                    val viewModel: QuoteViewModel = viewModel()
                    QuoteScreen(viewModel = viewModel)
                }
            }
        }
    }
}
