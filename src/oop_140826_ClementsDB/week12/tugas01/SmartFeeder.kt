package oop_140826_ClementsDB.week12.tugas01

fun dispenseKibble(requestedGram: Int, availableGram: Int, isJammed: Boolean): Int {
    require(requestedGram > 0) { "Porsi kibble harus lebih dari 0 gr" }

    if (isJammed) {
        throw DispenserJamException()
    }

    if (requestedGram > availableGram) {
        throw FoodEmptyException(requestedGram, availableGram)
    }

    println("Kibble berhasil dikeluarkan!")
    return availableGram - requestedGram
}

fun main() {
    var currentKibbleStock = 50

    println("=== JADWAL MAKAN 1 (PAGI) ===")
    try {
        currentKibbleStock = dispenseKibble(
            requestedGram = 80,
            availableGram = currentKibbleStock,
            isJammed = false
        )
        println("Sisa stok kibble: $currentKibbleStock gr")
    } catch (e: DispenserJamException) {
        println("Gagal mengeluarkan kibble (Hardware): ${e.message}")
    } catch (e: FoodEmptyException) {
        println("Gagal mengeluarkan kibble (Stok): ${e.message}")
    } catch (e: Exception) {
        println("Gagal mengeluarkan kibble (Umum): ${e.message}")
    } finally {
    println("Siklus pengecekan dispenser pagi selesai.")
    }

    println("\n=== JADWAL MAKAN 2 (SORE) ===")
    currentKibbleStock = 1000
    val eveningResult: Result<Int> = runCatching {
        dispenseKibble(
            requestedGram = 30,
            availableGram = currentKibbleStock,
            isJammed = false
        )
    }

    eveningResult
        .onSuccess { remaining ->
            currentKibbleStock = remaining
            println("Sisa stok kibble sore: $currentKibbleStock gr")
        }
        .onFailure { e ->
            println("Gagal mengeluarkan kibble sore: ${e.message}")
        }
}