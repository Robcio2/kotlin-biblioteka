package biblioteka

import java.time.Year

fun main() {
    val library = Library()
    addSampleBooks(library)

    var running = true
    while (running) {
        printMenu()
        when (readNumber("Wybierz opcję: ")) {
            1 -> showAllBooks(library)
            2 -> addNewBook(library)
            3 -> borrowBook(library)
            4 -> returnBook(library)
            5 -> searchBooks(library, byAuthor = false)
            6 -> searchBooks(library, byAuthor = true)
            0 -> {
                println("Do widzenia!")
                running = false
            }
            null -> println("To nie jest liczba. Wpisz numer opcji.")
            else -> println("Nie ma takiej opcji. Wybierz liczbę od 0 do 6.")
        }
    }
}

fun addSampleBooks(library: Library) {
    library.addBook(Book("Pan Tadeusz", "Adam Mickiewicz", 1834))
    library.addBook(Book("Lalka", "Bolesław Prus", 1890))
    library.addBook(Book("Quo vadis", "Henryk Sienkiewicz", 1896))
    library.addBook(Book("Solaris", "Stanisław Lem", 1961))
    library.addBook(Book("Ostatnie życzenie", "Andrzej Sapkowski", 1993))
}

fun printMenu() {
    println()
    println("========== BIBLIOTEKA ==========")
    println("1 - Wyświetl wszystkie książki")
    println("2 - Dodaj nową książkę")
    println("3 - Wypożycz książkę")
    println("4 - Zwróć książkę")
    println("5 - Szukaj po tytule")
    println("6 - Szukaj po autorze")
    println("0 - Zakończ program")
}

fun readText(prompt: String): String {
    print(prompt)
    return readlnOrNull()?.trim() ?: ""
}

fun readNumber(prompt: String): Int? = readText(prompt).toIntOrNull()

fun showAllBooks(library: Library) {
    val books = library.getBooks()
    if (books.isEmpty()) {
        println("Biblioteka jest pusta.")
        return
    }
    println("Książki w bibliotece (${books.size}):")
    books.forEach { it.printInfo() }
}

fun addNewBook(library: Library) {
    val title = readText("Tytuł: ")
    if (title.isEmpty()) {
        println("Tytuł nie może być pusty.")
        return
    }

    val author = readText("Autor: ")
    if (author.isEmpty()) {
        println("Autor nie może być pusty.")
        return
    }

    val currentYear = Year.now().value
    val year = readNumber("Rok wydania: ")
    if (year == null || year !in 1..currentYear) {
        println("Rok musi być liczbą od 1 do $currentYear.")
        return
    }

    if (library.addBook(Book(title, author, year))) {
        println("Dodano książkę \"$title\".")
    } else {
        println("Książka o tytule \"$title\" już jest w bibliotece.")
    }
}

fun borrowBook(library: Library) {
    val title = readText("Tytuł książki do wypożyczenia: ")
    val book = library.findByTitle(title)
    when {
        book == null -> println("Nie ma książki o tytule \"$title\".")
        book.borrow() -> println("Wypożyczono \"${book.title}\".")
        else -> println("Książka \"${book.title}\" jest już wypożyczona.")
    }
}

fun returnBook(library: Library) {
    val title = readText("Tytuł zwracanej książki: ")
    val book = library.findByTitle(title)
    when {
        book == null -> println("Nie ma książki o tytule \"$title\".")
        book.giveBack() -> println("Zwrócono \"${book.title}\". Dziękujemy!")
        else -> println("Książka \"${book.title}\" nie była wypożyczona.")
    }
}

fun searchBooks(library: Library, byAuthor: Boolean) {
    val phrase = readText(if (byAuthor) "Autor (lub jego fragment): " else "Tytuł (lub jego fragment): ")
    if (phrase.isEmpty()) {
        println("Wpisz chociaż jeden znak.")
        return
    }

    val found = if (byAuthor) library.searchByAuthor(phrase) else library.searchByTitle(phrase)
    if (found.isEmpty()) {
        println("Nic nie znaleziono dla \"$phrase\".")
        return
    }

    println("Znaleziono: ${found.size}")
    found.forEach {
        println("--------------------")
        it.printDetails()
    }
}
