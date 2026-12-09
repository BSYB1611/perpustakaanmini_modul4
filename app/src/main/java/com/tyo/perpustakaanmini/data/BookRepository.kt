package com.tyo.perpustakaanmini.data

import com.tyo.perpustakaanmini.model.Book

class BookRepository {
    fun getAllBooks(): List<Book> = sampleBooks
}
