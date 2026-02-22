package com.example.randomquoteapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel responsible for managing quote state across recompositions and configuration changes.
 *
 * Uses [StateFlow] to expose the current quote so the UI can collect it reactively.
 * State is preserved on screen rotation because ViewModel survives configuration changes.
 */
class QuoteViewModel : ViewModel() {

    // Internal mutable state – only the ViewModel can update this
    private val _currentQuote: MutableStateFlow<Quote> =
        MutableStateFlow(QuoteRepository.getRandomQuote())

    /** Publicly exposed, read-only state observed by the Compose UI. */
    val currentQuote: StateFlow<Quote> = _currentQuote.asStateFlow()

    /**
     * Fetches a new random quote that differs from the one currently displayed,
     * then updates [currentQuote] so the UI recomposes automatically.
     */
    fun loadNewQuote() {
        _currentQuote.value = QuoteRepository.getRandomQuote(currentQuote = _currentQuote.value)
    }
}
