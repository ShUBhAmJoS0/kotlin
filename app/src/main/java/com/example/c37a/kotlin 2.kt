package com.example.c37a

fun main(args: Array<String>) {
    val age = arrayOf(1, 2, 3)
    println("Age array: ${age.contentToString()}")

    println("The first element of age is ${age[0]}")
    println("The second element of age is ${age[1]}")
    println("The third element of age is ${age[2]}")

    println("***")

    val name = arrayOf("Ram", "Shyam", "Hari")
    println("Name array before change: ${name.contentToString()}")

    name[1] = "shubham"
    println("Name array after change: ${name.contentToString()}")

    println("The first element of name is ${name[0]}")
    println("The second element of name is ${name[1]}")
    println("The third element of name is ${name[2]}")

    println("Total number of names: ${name.size}")
}