package com.example.lenden.models


data class Expense(
    val id : Long = 0L,
    val amount: Double,
    val description: String,
    val timStamp: Long,
    val mainCategoryId: Int,
    val subCategoryId : Int? = null,
    val typeId : Int,
    val tags : Int? = null,
)

data class Type(
    val id : Int,
    val name : String,
    val icon : String? = null
)

data class Category(
    val id : Int,
    val name : String,
    val icon : String,
    val parentId : Int? = null
)

data class Tags(
    val id : Int,
    val name : String,
)
