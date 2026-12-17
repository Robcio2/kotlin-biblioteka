package biblioteka

import java.time.Year
import kotlin.system.exitProcess

fun main() {
    val library = Library()
    addSampleBooks(library)

    var running = true
    while (running) {
        printMenu()
        when (readNumber("Wybor: ")) {
            1 -> showAllBooks(library)
            2 -> addNewBook(library)
            3 -> borrowBook(library)
            4 -> returnBook(library)
            5 -> searchBooks(library, byAuthor = false)
            6 -> searchBooks(library, byAuthor = true)
            0 -> running = false
            null -> println("Podaj numer opcji.")
            else -> println("Nie ma takiej opcji.")
        }
    }
}

fun addSampleBooks(library: Library) {
    library.addBook(Book("Pan Tadeusz", "Adam Mickiewicz", 1834))
    library.addBook(Book("Lalka", "Boleslaw Prus", 1890))
    library.addBook(Book("Quo vadis", "Henryk Sienkiewicz", 1896))
    library.addBook(Book("Solaris", "Stanislaw Lem", 1961))
    library.addBook(Book("Ostatnie zyczenie", "Andrzej Sapkowski", 1993))
}

fun printMenu() {
    println()
    println("--- BIBLIOTEKA ---")
    println("1 - Wyswietl wszystkie ksiazki")
    println("2 - Dodaj nowa ksiazke")
    println("3 - Wypozycz ksiazke")
    println("4 - Zwroc ksiazke")
    println("5 - Szukaj po tytule")
    println("6 - Szukaj po autorze")
    println("0 - Zakoncz program")
}

fun readText(prompt: String): String {
    print(prompt)
    val line = readlnOrNull() ?: exitProcess(0)
    return line.trim()
}

fun readNumber(prompt: String): Int? = readText(prompt).toIntOrNull()

fun printNumbered(books: List<Book>) {
    books.forEachIndexed { index, book ->
        println("  ${index + 1}. ${book.title} (${book.author})")
    }
    println("  0. Powrot do menu")
}

fun showAllBooks(library: Library) {
    val books = library.getBooks()
    if (books.isEmpty()) {
        println("Brak ksiazek.")
        return
    }
    books.forEach { it.printInfo() }
}

fun addNewBook(library: Library) {
    val title = readText("Tytul: ")
    if (title.isEmpty()) {
        println("Tytul nie moze byc pusty.")
        return
    }

    val author = readText("Autor: ")
    if (author.isEmpty()) {
        println("Autor nie moze byc pusty.")
        return
    }

    val currentYear = Year.now().value
    val year = readNumber("Rok wydania: ")
    if (year == null || year !in 1..currentYear) {
        println("Niepoprawny rok (dozwolone 1-$currentYear).")
        return
    }

    if (library.addBook(Book(title, author, year))) {
        println("Dodano \"$title\".")
    } else {
        println("\"$title\" juz jest w bibliotece.")
    }
}

fun selectBook(library: Library, options: List<Book>): Book? {
    val input = readText("Numer z listy lub tytul: ")
    if (input.isEmpty()) return null

    val number = input.toIntOrNull()
    if (number == 0) return null
    val book = if (number != null) options.getOrNull(number - 1) else library.findByTitle(input)

    if (book == null) {
        if (number != null) println("Nie ma pozycji nr $number.")
        else println("Nie ma ksiazki \"$input\".")
    }
    return book
}

fun borrowBook(library: Library) {
    val available = library.getAvailableBooks()
    if (available.isEmpty()) {
        println("Wszystkie ksiazki sa wypozyczone.")
        return
    }

    println("Dostepne:")
    printNumbered(available)
    val book = selectBook(library, available) ?: return

    if (book.borrow()) println("Wypozyczono \"${book.title}\".")
    else println("\"${book.title}\" jest juz wypozyczona.")
}

fun returnBook(library: Library) {
    val borrowed = library.getBorrowedBooks()
    if (borrowed.isEmpty()) {
        println("Zadna ksiazka nie jest wypozyczona.")
        return
    }

    println("Wypozyczone:")
    printNumbered(borrowed)
    val book = selectBook(library, borrowed) ?: return

    if (book.giveBack()) println("Zwrocono \"${book.title}\".")
    else println("\"${book.title}\" nie byla wypozyczona.")
}

fun searchBooks(library: Library, byAuthor: Boolean) {
    val phrase = readText(if (byAuthor) "Autor: " else "Tytul: ")
    if (phrase.isEmpty()) return

    val found = if (byAuthor) library.searchByAuthor(phrase) else library.searchByTitle(phrase)
    if (found.isEmpty()) {
        println("Nic nie znaleziono.")
        return
    }

    found.forEach {
        println()
        it.printDetails()
    }
}
