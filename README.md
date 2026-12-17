# Biblioteka: konsolowy system zarządzania książkami (Kotlin)

Program konsolowy w Kotlinie do zarządzania małą biblioteką: przeglądanie, dodawanie, wypożyczanie, zwracanie i wyszukiwanie książek.

## Funkcje
- lista wszystkich książek ze statusem (dostępna / wypożyczona),
- dodawanie książek z walidacją danych (pusty tytuł/autor, niepoprawny rok, duplikaty),
- wypożyczanie i zwracanie z blokadą niedozwolonych operacji,
- wyszukiwanie po fragmencie tytułu lub autora, bez względu na wielkość liter,
- odporność na błędne dane w menu (tekst zamiast liczby, nieistniejąca opcja).

## Zastosowane elementy języka
`data class`, interfejs (`Borrowable`), funkcja rozszerzająca (`Book.printDetails()`), `MutableList`, `filter` / `find` / `forEach`, `when`, null safety (`?.`, `?:`, `toIntOrNull()`), enkapsulacja (`private`).

## Struktura
```
src/main/kotlin/biblioteka/
├── Main.kt            menu i obsługa użytkownika
├── Library.kt         przechowywanie i wyszukiwanie książek
├── Book.kt            model książki
├── Borrowable.kt      interfejs wypożyczania
└── BookExtensions.kt  funkcja rozszerzająca do wyświetlania szczegółów
```

## Uruchomienie
Wymagany JDK 25.
```
./gradlew run
```
albo w IntelliJ IDEA: `Main.kt` → ▶ przy `fun main()`.
