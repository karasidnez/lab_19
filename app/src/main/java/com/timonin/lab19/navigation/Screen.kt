package com.timonin.lab19.navigation

sealed class Screen(val route: String) {
    object BookList : Screen("book_list")
    object BookDetail : Screen("book_detail/{bookId}") {
        fun passId(id: Int) = "book_detail/$id"
    }
}