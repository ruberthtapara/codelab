package smarthome

fun main() {
    val miTv = SmartTvDevice("Smart TV LG", "Entretenimiento")
    val miLuz = SmartLightDevice("Foco Phillips", "Iluminación")
    val miHogar = SmartHome(miTv, miLuz)
    miTv.printDeviceInfo()
    miLuz.printDeviceInfo()
    miHogar.turnOnTv()
    miHogar.turnOnLight()
    miHogar.decreaseTvVolume()
    miHogar.changeToPreviousChannel()
    miHogar.decreaseLightBrightness()
    println("Dispositivos encendidos: ${miHogar.deviceTurnOnCount}")
}