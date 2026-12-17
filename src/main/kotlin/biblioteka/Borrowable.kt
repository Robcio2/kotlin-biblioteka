package biblioteka

interface Borrowable {
    fun borrow(): Boolean
    fun giveBack(): Boolean
}
