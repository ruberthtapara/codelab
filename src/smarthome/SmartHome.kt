package smarthome

class SmartHome(
    val smartTvDevice: SmartTvDevice,
    val smartLightDevice: SmartLightDevice
) {
    var deviceTurnOnCount = 0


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
    fun decreaseTvVolume() {
        if (smartTvDevice.deviceStatus == "on") {
            smartTvDevice.decreaseVolume()
        }
    }
    fun changeTvChannelToPrevious() {
        if (smartTvDevice.deviceStatus == "on") {
            smartTvDevice.previousChannel()
        }
    }
    fun decreaseLightBrightness() {
        if (smartLightDevice.deviceStatus == "on") {
            smartLightDevice.decreaseBrightness()
        }
    }
    fun printSmartTvInfo() {
        smartTvDevice.printDeviceInfo()
    }
    fun printSmartLightInfo() {
        smartLightDevice.printDeviceInfo()
    }
}