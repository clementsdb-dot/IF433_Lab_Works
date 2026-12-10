package oop_140826_ClementsDB.week10.tugas01

class WalletRepository<T> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> {
        return items.toList()
    }

    fun findByName(targetName: String, ignoreCase: Boolean = true): List<T> {
        return items.filter { it is Named && it.name.equals(targetName, ignoreCase = ignoreCase) }
    }
}