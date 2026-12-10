package oop_140826_ClementsDB.week10.tugas01

fun main() {
    val coinRepo = WalletRepository<Coin>()

    coinRepo.add(Coin("BTC", 0.5))
    coinRepo.add(Coin("ETH", 4.2))
    coinRepo.add(Coin("USDT", 1500.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())

    println("=== API Response ===")
    println("Status: ${response.status}")
    response.data.forEach { coin ->
        println("- ${coin.name}: ${coin.balance}")
    }
}