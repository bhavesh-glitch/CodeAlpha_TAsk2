package com.example.randomquoteapp

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.randomquoteapp.ui.theme.RandomQuoteAppTheme

/**
 * Root screen composable for the Random Quote Generator.
 *
 * Observes [QuoteViewModel.currentQuote] via [collectAsState] so the UI automatically
 * recomposes whenever a new quote is loaded. An [AnimatedContent] block provides a
 * smooth crossfade transition between quotes.
 *
 * @param viewModel The [QuoteViewModel] that drives the UI state.
 */
@Composable
fun QuoteScreen(viewModel: QuoteViewModel) {
    // Collect StateFlow as Compose State – recomposition triggers on each new quote
    val currentQuote by viewModel.currentQuote.collectAsState()

    QuoteContent(
        quote = currentQuote,
        onNewQuote = { viewModel.loadNewQuote() }
    )
}

/**
 * Stateless composable that renders the quote card and button.
 * Separating state-holding ([QuoteScreen]) from rendering ([QuoteContent]) makes previews easy.
 *
 * @param quote    The [Quote] to display.
 * @param onNewQuote Callback invoked when the user requests a new quote.
 */
@Composable
fun QuoteContent(
    quote: Quote,
    onNewQuote: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.widthIn(max = 600.dp) // Keeps layout readable on tablets too
        ) {

            // ── Quote Card ──────────────────────────────────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 12.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                // AnimatedContent cross-fades between different quotes
                AnimatedContent(
                    targetState = quote,
                    transitionSpec = {
                        fadeIn() togetherWith fadeOut()
                    },
                    label = "QuoteFadeAnimation"
                ) { animatedQuote ->

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 28.dp, vertical = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        // Opening quotation mark decoration
                        Text(
                            text = "\u201C",
                            fontSize = 80.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                            lineHeight = 40.sp,
                            modifier = Modifier
                                .align(Alignment.Start)
                                .padding(bottom = 8.dp)
                        )

                        // Quote text – headline style, centered
                        Text(
                            text = animatedQuote.text,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 32.sp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Divider line
                        Box(
                            modifier = Modifier
                                .size(width = 60.dp, height = 2.dp)
                                .align(Alignment.CenterHorizontally)
                        ) {
                            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                                drawLine(
                                    color = androidx.compose.ui.graphics.Color.Gray.copy(alpha = 0.4f),
                                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                                    end = androidx.compose.ui.geometry.Offset(size.width, 0f),
                                    strokeWidth = 2f
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Author name – body/label style
                        Text(
                            text = "— ${animatedQuote.author}",
                            style = MaterialTheme.typography.bodyLarge,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // ── Spacing ─────────────────────────────────────────────────────────────────
            Spacer(modifier = Modifier.height(48.dp))

            // ── New Quote Button ─────────────────────────────────────────────────────────
            Button(
                onClick = onNewQuote,
                shape = RoundedCornerShape(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                ),
                modifier = Modifier
                    .fillMaxWidth(fraction = 0.7f)
                    .height(56.dp)
            ) {
                Text(
                    text = "New Quote",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

// ── Preview ──────────────────────────────────────────────────────────────────────────────────────

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun QuoteScreenPreview() {
    RandomQuoteAppTheme {
        QuoteContent(
            quote = Quote(
                text = "Stay hungry, stay foolish.",
                author = "Steve Jobs"
            ),
            onNewQuote = {}
        )
    }
}
