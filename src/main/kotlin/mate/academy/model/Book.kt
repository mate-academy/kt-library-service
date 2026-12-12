package mate.academy.model

import mate.academy.model.Author

data class Book(val title: String,
                val authors: List<Author>,
                val publicationYear: Int,
                val genre: String,
                val isbn: String)
