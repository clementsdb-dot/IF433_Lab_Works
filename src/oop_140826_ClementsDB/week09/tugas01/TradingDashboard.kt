package oop_140826_ClementsDB.week09.tugas01

fun main() {
    val tradeHistory = listOf(
        TradeLog("BTCUSDT", "LONG", 20, 12.5, "CLOSED"),
        TradeLog("BTCUSDT", "SHORT", 10, -6.2, "CLOSED"),
        TradeLog("ETHUSDT", "LONG", 15, 8.4, "OPEN"),
        TradeLog("ETHUSDT", "SHORT", 25, -9.1, "CLOSED"),
        TradeLog("SOLUSDT", "LONG", 10, 4.8, "CLOSED"),
        TradeLog("BTCUSDT", "LONG", 50, -3.5, "OPEN")
    )

    println("Total logs: ${tradeHistory.size}")

    val closedTrades = tradeHistory.filter { it.status == "CLOSED" }
    println("Closed trades count: ${closedTrades.size}")

    val winningTrades = closedTrades.filter { it.roe > 0 }
    println("Winning trades count: ${winningTrades.size}")

    val losingTrades = closedTrades.filter { it.roe <= 0 }
    println("Losing trades count: ${losingTrades.size}")

    val topPerformersString = winningTrades
        .sortedByDescending { it.roe }
        .map { "WIN [${it.pair} - ${it.position}]: +${it.roe}% ROE (Lev: ${it.leverage}x)" }

    val worstPerformersString = losingTrades
        .sortedBy { it.roe }
        .map { "LOSS [${it.pair} - ${it.position}]: ${it.roe}% ROE (Lev: ${it.leverage}x)" }

    val uniquePairs = tradeHistory
        .map { it.pair }
        .toSet()

    println("=== CRYPTO TRADING DASHBOARD ===")
    topPerformersString.forEach { println(it) }

    worstPerformersString.forEach { println(it) }
    println("Unique Pairs: $uniquePairs")

}