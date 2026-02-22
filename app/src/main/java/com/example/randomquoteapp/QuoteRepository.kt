package com.example.randomquoteapp

/**
 * Local repository that holds a curated list of inspirational quotes.
 * Provides a method to fetch a random quote while avoiding consecutive duplicates.
 */
object QuoteRepository {

    /** The complete list of available quotes. */
    val quotes: List<Quote> = listOf(
        Quote("Be yourself; everyone else is already taken.", "Oscar Wilde"),
        Quote("Stay hungry, stay foolish.", "Steve Jobs"),
        Quote("Do what you can, with what you have, where you are.", "Theodore Roosevelt"),
        Quote("In the middle of every difficulty lies opportunity.", "Albert Einstein"),
        Quote("It does not matter how slowly you go as long as you do not stop.", "Confucius"),
        Quote("Life is what happens when you're busy making other plans.", "John Lennon"),
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
        Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"),
        Quote("You miss 100% of the shots you don't take.", "Wayne Gretzky"),
        Quote("Whether you think you can or you think you can't, you're right.", "Henry Ford"),
        Quote("I have not failed. I've just found 10,000 ways that won't work.", "Thomas Edison"),
        Quote("The only impossible journey is the one you never begin.", "Tony Robbins"),
        Quote("In three words I can sum up everything I've learned about life: it goes on.", "Robert Frost"),
        Quote("An unexamined life is not worth living.", "Socrates"),
        Quote("Spread love everywhere you go. Let no one ever come to you without leaving happier.", "Mother Teresa"),
        Quote("When you reach the end of your rope, tie a knot in it and hang on.", "Franklin D. Roosevelt"),
        Quote("Always remember that you are absolutely unique. Just like everyone else.", "Margaret Mead"),
        Quote("Don't judge each day by the harvest you reap but by the seeds that you plant.", "Robert Louis Stevenson"),
        Quote("The best time to plant a tree was 20 years ago. The second best time is now.", "Chinese Proverb"),
        Quote("An eye for an eye will only make the whole world blind.", "Mahatma Gandhi"),
        Quote("The journey of a thousand miles begins with one step.", "Lao Tzu"),
        Quote("That which does not kill us makes us stronger.", "Friedrich Nietzsche"),
        Quote("Darkness cannot drive out darkness; only light can do that.", "Martin Luther King Jr."),
        Quote("We accept the love we think we deserve.", "Stephen Chbosky"),
        Quote("Not all those who wander are lost.", "J.R.R. Tolkien"),
        Quote("You only live once, but if you do it right, once is enough.", "Mae West"),
        Quote("To be yourself in a world that is constantly trying to make you something else is the greatest accomplishment.", "Ralph Waldo Emerson"),
        Quote("Two roads diverged in a wood, and I took the one less traveled by.", "Robert Frost")
    )

    /**
     * Returns a random [Quote] that is different from [currentQuote].
     * Guarantees no consecutive duplicates when the list has more than one entry.
     *
     * @param currentQuote The quote currently displayed (may be null on first load).
     * @return A randomly selected [Quote].
     */
    fun getRandomQuote(currentQuote: Quote? = null): Quote {
        if (quotes.size <= 1) return quotes.first()

        var newQuote: Quote
        do {
            newQuote = quotes.random()
        } while (newQuote == currentQuote)

        return newQuote
    }
}
