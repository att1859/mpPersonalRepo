package com.example.console.practice

fun main() {

    val person = Person().apply {
        name = "Alice"
        age = 25
    }
    println(person)
    // List of 연습
//    val fruits = listOf("Apple", "Banana", "Cherry")
//    for((index,fruit) in fruits.withIndex()){
//        println("Index $index: $fruit")
//    }
//
//    val indexedFruits = fruits.mapIndexed { index, fruit ->
//        "Item $index:$fruit"
//    }
//    val fruits2 = fruits.map { it }
//    println(indexedFruits)
//    println(fruits2)
}

class Person {
    var name: String = "Unknown"
    var age: Int = 0
    override fun toString() = "Person(name=$name, age=$age)"
}