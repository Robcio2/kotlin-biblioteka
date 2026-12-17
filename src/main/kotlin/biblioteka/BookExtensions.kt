package biblioteka

fun Book.printDetails() {
    println("Tytuł:       $title")
    println("Autor:       $author")
    println("Rok wydania: $year")
    println("Status:      $statusText")
}
