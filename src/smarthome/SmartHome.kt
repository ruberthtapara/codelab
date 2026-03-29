package smarthome

class SmartHome(
    val smartTvDevice: SmartTvDevice,
    val smartLightDevice: SmartLightDevice
) {
    var deviceTurnOnCount = 0
    fun decreaseTvVolume() {
        if (smartTvDevice.deviceStatus == "on") {
            smartTvDevice.decreaseVolume()
        }
    }
    fun changeToPreviousChannel() {
        if (smartTvDevice.deviceStatus == "on") {
            smartTvDevice.previousChannel()
        }
    }
    fun decreaseLightBrightness() {
        if (smartLightDevice.deviceStatus == "on") {
            smartLightDevice.decreaseBrightness()
        }
    }
    fun turnOnTv() {
        if (smartTvDevice.deviceStatus != "on") {
            smartTvDevice.deviceStatus = "on"
            deviceTurnOnCount++
        }
    }
    fun turnOnLight() {
        if (smartLightDevice.deviceStatus != "on") {
            smartLightDevice.deviceStatus = "on"
            deviceTurnOnCount++
        }
    }
}