package smarthome

fun main() {
    val miTv = SmartTvDevice("Smart TV LG", "Entretenimiento")
    val miLuz = SmartLightDevice("Foco Phillips", "Iluminación")
    val miHogar = SmartHome(miTv, miLuz)

    println(" Información desde SmartHome ")
    miHogar.printSmartTvInfo()
    miHogar.printSmartLightInfo()
    miHogar.turnOnTv()
    miHogar.turnOnLight()
    println("\n Ejecutando acciones ")
    miHogar.decreaseTvVolume()
    miHogar.changeTvChannelToPrevious()
    miHogar.decreaseLightBrightness()
    println("Acciones completadas. Equipos encendidos: ${miHogar.deviceTurnOnCount}")
}