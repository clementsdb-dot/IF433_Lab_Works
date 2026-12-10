package oop_140826_ClementsDB.week10.tugas01

data class ApiResponse<T>(
    val status: String,
    val data: T
)