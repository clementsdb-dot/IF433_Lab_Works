package oop_140826_ClementsDB.week09.tugas01

data class TradeLog(
    val pair: String,
    val position: String,
    val leverage: Int,
    val roe: Double,
    val status: String
)