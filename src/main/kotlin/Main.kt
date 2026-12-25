package org.example


fun main() {
    val map = HashMap<String, MutableList<String>>();
    map["fruits"] = mutableListOf("apple", "banana"); println(map["fruits"])

    map.containsKey("fruits"); for ((key, values) in map) { println("$key -> $values") }

    map.getOrPut("fruits") { mutableListOf() }.add("banana")
}