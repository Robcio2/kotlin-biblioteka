package biblioteka

data class Book(
    val title: String,
    val author: String,
    val year: Int,
    var isAvailable: Boolean = true
) : Borrowable {

    val statusText: String
        get() = if (isAvailable) "dostępna" else "wypożyczona"

    override fun borrow(): Boolean {
        if (!isAvailable) return false
        isAvailable = false
        return true
    }

    override fun giveBack(): Boolean {
        if (isAvailable) return false
        isAvailable = true
        return true
    }

    fun printInfo() {
        println("$title – $author ($year) [$statusText]")
    }
}
