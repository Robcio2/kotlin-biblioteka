package biblioteka

class Library {

    private val books: MutableList<Book> = mutableListOf()

    fun addBook(book: Book): Boolean {
        if (findByTitle(book.title) != null) return false
        books.add(book)
        return true
    }

    fun getBooks(): List<Book> = books.toList()

    fun getAvailableBooks(): List<Book> = books.filter { it.isAvailable }

    fun getBorrowedBooks(): List<Book> = books.filter { !it.isAvailable }

    fun findByTitle(title: String): Book? =
        books.find { it.title.equals(title.trim(), ignoreCase = true) }

    fun searchByTitle(phrase: String): List<Book> =
        books.filter { it.title.contains(phrase.trim(), ignoreCase = true) }

    fun searchByAuthor(phrase: String): List<Book> =
        books.filter { it.author.contains(phrase.trim(), ignoreCase = true) }
}
