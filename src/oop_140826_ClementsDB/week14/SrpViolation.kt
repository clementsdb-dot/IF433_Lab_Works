package oop_140826_ClementsDB.week14
import java.io.File
import java.io.FileNotFoundException

data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)

fun TradeRecord.toCsv(): String {
    return "$id,$symbol,$type,$margin,$pnl"
}

fun fromCsvTrade(line: String): TradeRecord? {
    return try {
        val parts = line.split(",")
        if (parts.size != 5) {
            throw IllegalArgumentException("Jumlah kolom tidak sesuai")
        }

        val id = parts[0].trim().toInt()
        val symbol = parts[1].trim()
        val type = parts[2].trim()
        val margin = parts[3].trim().toDouble()
        val pnl = parts[4].trim().toDouble()

        TradeRecord(
            id = id,
            symbol = symbol,
            type = type,
            margin = margin,
            pnl = pnl
        )
    } catch (e: Exception) {
        println("(Log) Data korup diabaikan: $line")
        null
    }
}

fun saveTrades(trades: List<TradeRecord>, path: String) {
    File(path).printWriter().use { writer ->
        trades.forEach { trade ->
            writer.println(trade.toCsv())
        }
    }
}

fun loadTrades(path: String): List<TradeRecord> {
    return try {
        File(path).readLines().mapNotNull { fromCsvTrade(it) }
    } catch (e: FileNotFoundException) {
        println("Error: File tidak ditemukan!")
        emptyList()
    }
}

fun main() {
    val mockTrades = listOf(
        TradeRecord(id = 1, symbol = "BTCUSDT", type = "LONG", margin = 500.0, pnl = 85.5),
        TradeRecord(id = 2, symbol = "ETHUSDT", type = "SHORT", margin = 250.0, pnl = -18.25),
        TradeRecord(id = 3, symbol = "SOLUSDT", type = "LONG", margin = 150.0, pnl = 32.0)
    )

    saveTrades(mockTrades, path = "crypto_trades.csv")
    println("Berhasil menyimpan ${mockTrades.size} data trade ke crypto_trades.csv")

    File("crypto_trades.csv").appendText("CORRUPT_ID,DOGEUSDT,Hold,XX,YY\n")

    val loadedData = loadTrades("crypto_trades.csv")
    val totalPnl = loadedData.sumOf { it.pnl }

    println("\n=== RIWAYAT TRANSAKSI VALID ===")
    loadedData.forEach { trade ->
        println("ID: ${trade.id} | ${trade.symbol} | ${trade.type} | Margin: ${trade.margin} | PnL: ${trade.pnl}")
    }
    println("==== TOTAL PnL BERSIH: $totalPnl ====")
}