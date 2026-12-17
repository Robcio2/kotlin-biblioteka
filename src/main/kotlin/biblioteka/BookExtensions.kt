package biblioteka

fun Book.printDetails() {
    println("Tytul:  $title")
    println("Autor:  $author")
    println("Rok:    $year")
    println("Status: $statusText")
}
