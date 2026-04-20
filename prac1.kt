fun main() {
    val books = mutableListOf<String>()

    while (true) {
        println("\n--- Library Management System ---")
        println("1. Add Book")
        println("2. View Books")
        println("3. Search Book")
        println("4. Delete Book")
        println("5. Exit")
        print("Enter choice: ")

        when (readLine()?.toIntOrNull()) {

            1 -> {
                print("Enter book name: ")
                val book = readLine().toString()
                books.add(book)
                println("Book added successfully!")
            }

            2 -> {
                println("\nAvailable Books:")
                if (books.isEmpty()) {
                    println("No books available.")
                } else {
                    books.forEachIndexed { index, book ->
                        println("${index + 1}. $book")
                    }
                }
            }

            3 -> {
                print("Enter book to search: ")
                val search = readLine()
                if (books.contains(search)) {
                    println("Book found!")
                } else {
                    println("Book not found.")
                }
            }

            4 -> {
                print("Enter book to delete: ")
                val delete = readLine()
                if (books.remove(delete)) {
                    println("Book deleted.")
                } else {
                    println("Book not found.")
                }
            }

            5 -> {
                println("Exiting...")
                return
            }

            else -> println("Invalid choice!")
        }
    }
}