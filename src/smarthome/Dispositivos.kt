package smarthome

open class SmartDevice(val name: String, val category: String) {

    var deviceStatus = "off"
    val deviceType = "Wireless"
    fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}
class SmartTvDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    var speakerVolume = 10
    var channelNumber = 1
    fun decreaseVolume() {
        speakerVolume--
    }
    fun previousChannel() {
        channelNumber--
    }
}
class SmartLightDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {
    var brightnessLevel = 50
    fun decreaseBrightness() {
        brightnessLevel--
    }
}