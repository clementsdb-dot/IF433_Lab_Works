package oop_140826_ClementsDB.week11.tugas01

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()

    SmartDevice(
        name = "Philips WiZ Living Room",
        category = "Lighting"
    ).apply {
        isOnline = true
        powerLoad = 12
    }.also { device ->
        homeDevices.add(device)
        println("Perangkat ditambahkan: ${device.name}")
    }

    SmartDevice("Ezviz Outdoor", "Camera").apply {
        isOnline = true
        powerLoad = 5
    }.also {
        println("(LOG) Kamera terhubung")
        homeDevices.add(it)
    }

    val acDevice = run {
        println("Menyiapkan perangkat AC Inverter...")
        SmartDevice("Daikin Inverter (Kabel 3x2.5)", "HVAC", false, 800)
    }
    homeDevices.add(acDevice)

    homeDevices.add(SmartDevice("Picolo's Auto Feeder", "Pet Care", true, 10))

    val searchResult = homeDevices.find { it.category == "Camera" }
    searchResult?.let {
        println(it.diagnose())
    }

    with(homeDevices) {
        println("\n=== RINGKASAN SMART HOME ===")
        println("Total perangkat terdaftar: ${this.size}")
        forEach { device ->
            println("- ${device.diagnose()}")
        }
    }

    val totalPower = homeDevices.run { sumOf { it.powerLoad } }
    println("\nTotal beban daya seluruh perangkat: $totalPower Watt")

    println("\n=== DIAGNOSTIK SEMUA PERANGKAT ===")
    homeDevices.forEach { device ->
        println(device.diagnose())
    }
}