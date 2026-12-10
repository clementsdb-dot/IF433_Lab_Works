package oop_140826_ClementsDB.week11

fun main() {
    println("=== TEST LET FUNCTION ===")
    val result = "Kotlin".run {
        println("Memproses kata: ${this}")
        length * 2
    }
    println("Hasil kalkulasi run: $result")
}