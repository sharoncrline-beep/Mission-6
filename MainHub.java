public class MainHub {
    public static void main(String[] args) {

        //!Upcasting: objek SmartLamp disimpan dalam wadah SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.10");

        //!Memanggil turnOn() - bisa karena SmartDevice punya method ini
        device.turnOn();

        //!Downcasting: mengubah wadah SmartDevice kembali ke SmartLamp
        //!agar bisa mengakses connectWifi() yang TIDAK dimiliki SmartDevice
        SmartLamp lamp = (SmartLamp) device;
        lamp.connectWifi();
    }
}