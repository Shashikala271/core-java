class Esp32Runner {

    public static void main(String[] esp) {

        System.out.println("Started with Encapsulation.............");

        Esp32 e1 = new Esp32();
        e1.setDeviceId(1);
        e1.setDeviceName("ESP32-A");
        e1.setWifiName("WiFi1");
        e1.setBluetoothVersion("5.0");
        e1.setVoltage(3.3);
        e1.setGpioPins(34);
        e1.setConnected(true);

        System.out.println("Id: " + e1.getDeviceId());
        System.out.println("Name: " + e1.getDeviceName());
        System.out.println("WiFi: " + e1.getWifiName());
        System.out.println("Bluetooth: " + e1.getBluetoothVersion());
        System.out.println("Voltage: " + e1.getVoltage());
        System.out.println("GPIO: " + e1.getGpioPins());
        System.out.println("Connected: " + e1.isConnected());
        System.out.println("--------------------------------");

        Esp32 e2 = new Esp32();
        e2.setDeviceId(2);
        e2.setDeviceName("ESP32-B");
        e2.setWifiName("WiFi2");
        e2.setBluetoothVersion("4.2");
        e2.setVoltage(3.3);
        e2.setGpioPins(30);
        e2.setConnected(false);

        System.out.println("Id: " + e2.getDeviceId());
        System.out.println("Name: " + e2.getDeviceName());
        System.out.println("WiFi: " + e2.getWifiName());
        System.out.println("Bluetooth: " + e2.getBluetoothVersion());
        System.out.println("Voltage: " + e2.getVoltage());
        System.out.println("GPIO: " + e2.getGpioPins());
        System.out.println("Connected: " + e2.isConnected());
        System.out.println("--------------------------------");

        Esp32 e3 = new Esp32();
        e3.setDeviceId(3);
        e3.setDeviceName("ESP32-C");
        e3.setWifiName("WiFi3");
        e3.setBluetoothVersion("5.0");
        e3.setVoltage(3.3);
        e3.setGpioPins(28);
        e3.setConnected(true);

        System.out.println("Id: " + e3.getDeviceId());
        System.out.println("Name: " + e3.getDeviceName());
        System.out.println("WiFi: " + e3.getWifiName());
        System.out.println("Bluetooth: " + e3.getBluetoothVersion());
        System.out.println("Voltage: " + e3.getVoltage());
        System.out.println("GPIO: " + e3.getGpioPins());
        System.out.println("Connected: " + e3.isConnected());
        System.out.println("--------------------------------");

        Esp32 e4 = new Esp32();
        e4.setDeviceId(4);
        e4.setDeviceName("ESP32-D");
        e4.setWifiName("WiFi4");
        e4.setBluetoothVersion("4.0");
        e4.setVoltage(3.3);
        e4.setGpioPins(26);
        e4.setConnected(false);

        System.out.println("Id: " + e4.getDeviceId());
        System.out.println("Name: " + e4.getDeviceName());
        System.out.println("WiFi: " + e4.getWifiName());
        System.out.println("Bluetooth: " + e4.getBluetoothVersion());
        System.out.println("Voltage: " + e4.getVoltage());
        System.out.println("GPIO: " + e4.getGpioPins());
        System.out.println("Connected: " + e4.isConnected());
        System.out.println("--------------------------------");

        Esp32 e5 = new Esp32();
        e5.setDeviceId(5);
        e5.setDeviceName("ESP32-E");
        e5.setWifiName("WiFi5");
        e5.setBluetoothVersion("5.0");
        e5.setVoltage(3.3);
        e5.setGpioPins(25);
        e5.setConnected(true);

        System.out.println("Id: " + e5.getDeviceId());
        System.out.println("Name: " + e5.getDeviceName());
        System.out.println("WiFi: " + e5.getWifiName());
        System.out.println("Bluetooth: " + e5.getBluetoothVersion());
        System.out.println("Voltage: " + e5.getVoltage());
        System.out.println("GPIO: " + e5.getGpioPins());
        System.out.println("Connected: " + e5.isConnected());
        System.out.println("--------------------------------");
		
		
		Esp32 e6 = new Esp32();
e6.setDeviceId(6);
e6.setDeviceName("ESP32-F");
e6.setWifiName("WiFi6");
e6.setBluetoothVersion("5.0");
e6.setVoltage(3.3);
e6.setGpioPins(24);
e6.setConnected(false);

System.out.println("Id: " + e6.getDeviceId());
System.out.println("Name: " + e6.getDeviceName());
System.out.println("WiFi: " + e6.getWifiName());
System.out.println("Bluetooth: " + e6.getBluetoothVersion());
System.out.println("Voltage: " + e6.getVoltage());
System.out.println("GPIO: " + e6.getGpioPins());
System.out.println("Connected: " + e6.isConnected());
System.out.println("--------------------------------");

Esp32 e7 = new Esp32();
e7.setDeviceId(7);
e7.setDeviceName("ESP32-G");
e7.setWifiName("WiFi7");
e7.setBluetoothVersion("4.2");
e7.setVoltage(3.3);
e7.setGpioPins(23);
e7.setConnected(true);

System.out.println("Id: " + e7.getDeviceId());
System.out.println("Name: " + e7.getDeviceName());
System.out.println("WiFi: " + e7.getWifiName());
System.out.println("Bluetooth: " + e7.getBluetoothVersion());
System.out.println("Voltage: " + e7.getVoltage());
System.out.println("GPIO: " + e7.getGpioPins());
System.out.println("Connected: " + e7.isConnected());
System.out.println("--------------------------------");

Esp32 e8 = new Esp32();
e8.setDeviceId(8);
e8.setDeviceName("ESP32-H");
e8.setWifiName("WiFi8");
e8.setBluetoothVersion("5.0");
e8.setVoltage(3.3);
e8.setGpioPins(22);
e8.setConnected(false);

System.out.println("Id: " + e8.getDeviceId());
System.out.println("Name: " + e8.getDeviceName());
System.out.println("WiFi: " + e8.getWifiName());
System.out.println("Bluetooth: " + e8.getBluetoothVersion());
System.out.println("Voltage: " + e8.getVoltage());
System.out.println("GPIO: " + e8.getGpioPins());
System.out.println("Connected: " + e8.isConnected());
System.out.println("--------------------------------");

Esp32 e9 = new Esp32();
e9.setDeviceId(9);
e9.setDeviceName("ESP32-I");
e9.setWifiName("WiFi9");
e9.setBluetoothVersion("4.0");
e9.setVoltage(3.3);
e9.setGpioPins(21);
e9.setConnected(true);

System.out.println("Id: " + e9.getDeviceId());
System.out.println("Name: " + e9.getDeviceName());
System.out.println("WiFi: " + e9.getWifiName());
System.out.println("Bluetooth: " + e9.getBluetoothVersion());
System.out.println("Voltage: " + e9.getVoltage());
System.out.println("GPIO: " + e9.getGpioPins());
System.out.println("Connected: " + e9.isConnected());
System.out.println("--------------------------------");

Esp32 e10 = new Esp32();
e10.setDeviceId(10);
e10.setDeviceName("ESP32-J");
e10.setWifiName("WiFi10");
e10.setBluetoothVersion("5.0");
e10.setVoltage(3.3);
e10.setGpioPins(20);
e10.setConnected(false);

System.out.println("Id: " + e10.getDeviceId());
System.out.println("Name: " + e10.getDeviceName());
System.out.println("WiFi: " + e10.getWifiName());
System.out.println("Bluetooth: " + e10.getBluetoothVersion());
System.out.println("Voltage: " + e10.getVoltage());
System.out.println("GPIO: " + e10.getGpioPins());
System.out.println("Connected: " + e10.isConnected());
System.out.println("--------------------------------");

Esp32 e11 = new Esp32();
e11.setDeviceId(11);
e11.setDeviceName("ESP32-K");
e11.setWifiName("WiFi11");
e11.setBluetoothVersion("5.0");
e11.setVoltage(3.3);
e11.setGpioPins(19);
e11.setConnected(true);

System.out.println("Id: " + e11.getDeviceId());
System.out.println("Name: " + e11.getDeviceName());
System.out.println("WiFi: " + e11.getWifiName());
System.out.println("Bluetooth: " + e11.getBluetoothVersion());
System.out.println("Voltage: " + e11.getVoltage());
System.out.println("GPIO: " + e11.getGpioPins());
System.out.println("Connected: " + e11.isConnected());
System.out.println("--------------------------------");

Esp32 e12 = new Esp32();
e12.setDeviceId(12);
e12.setDeviceName("ESP32-L");
e12.setWifiName("WiFi12");
e12.setBluetoothVersion("4.2");
e12.setVoltage(3.3);
e12.setGpioPins(18);
e12.setConnected(false);

System.out.println("Id: " + e12.getDeviceId());
System.out.println("Name: " + e12.getDeviceName());
System.out.println("WiFi: " + e12.getWifiName());
System.out.println("Bluetooth: " + e12.getBluetoothVersion());
System.out.println("Voltage: " + e12.getVoltage());
System.out.println("GPIO: " + e12.getGpioPins());
System.out.println("Connected: " + e12.isConnected());
System.out.println("--------------------------------");

Esp32 e13 = new Esp32();
e13.setDeviceId(13);
e13.setDeviceName("ESP32-M");
e13.setWifiName("WiFi13");
e13.setBluetoothVersion("5.0");
e13.setVoltage(3.3);
e13.setGpioPins(17);
e13.setConnected(true);

System.out.println("Id: " + e13.getDeviceId());
System.out.println("Name: " + e13.getDeviceName());
System.out.println("WiFi: " + e13.getWifiName());
System.out.println("Bluetooth: " + e13.getBluetoothVersion());
System.out.println("Voltage: " + e13.getVoltage());
System.out.println("GPIO: " + e13.getGpioPins());
System.out.println("Connected: " + e13.isConnected());
System.out.println("--------------------------------");

Esp32 e14 = new Esp32();
e14.setDeviceId(14);
e14.setDeviceName("ESP32-N");
e14.setWifiName("WiFi14");
e14.setBluetoothVersion("4.0");
e14.setVoltage(3.3);
e14.setGpioPins(16);
e14.setConnected(false);

System.out.println("Id: " + e14.getDeviceId());
System.out.println("Name: " + e14.getDeviceName());
System.out.println("WiFi: " + e14.getWifiName());
System.out.println("Bluetooth: " + e14.getBluetoothVersion());
System.out.println("Voltage: " + e14.getVoltage());
System.out.println("GPIO: " + e14.getGpioPins());
System.out.println("Connected: " + e14.isConnected());
System.out.println("--------------------------------");

Esp32 e15 = new Esp32();
e15.setDeviceId(15);
e15.setDeviceName("ESP32-O");
e15.setWifiName("WiFi15");
e15.setBluetoothVersion("5.0");
e15.setVoltage(3.3);
e15.setGpioPins(15);
e15.setConnected(true);

System.out.println("Id: " + e15.getDeviceId());
System.out.println("Name: " + e15.getDeviceName());
System.out.println("WiFi: " + e15.getWifiName());
System.out.println("Bluetooth: " + e15.getBluetoothVersion());
System.out.println("Voltage: " + e15.getVoltage());
System.out.println("GPIO: " + e15.getGpioPins());
System.out.println("Connected: " + e15.isConnected());
System.out.println("--------------------------------");

Esp32 e16 = new Esp32();
e16.setDeviceId(16);
e16.setDeviceName("ESP32-P");
e16.setWifiName("WiFi16");
e16.setBluetoothVersion("4.2");
e16.setVoltage(3.3);
e16.setGpioPins(14);
e16.setConnected(false);

System.out.println("Id: " + e16.getDeviceId());
System.out.println("Name: " + e16.getDeviceName());
System.out.println("WiFi: " + e16.getWifiName());
System.out.println("Bluetooth: " + e16.getBluetoothVersion());
System.out.println("Voltage: " + e16.getVoltage());
System.out.println("GPIO: " + e16.getGpioPins());
System.out.println("Connected: " + e16.isConnected());
System.out.println("--------------------------------");

Esp32 e17 = new Esp32();
e17.setDeviceId(17);
e17.setDeviceName("ESP32-Q");
e17.setWifiName("WiFi17");
e17.setBluetoothVersion("5.0");
e17.setVoltage(3.3);
e17.setGpioPins(13);
e17.setConnected(true);

System.out.println("Id: " + e17.getDeviceId());
System.out.println("Name: " + e17.getDeviceName());
System.out.println("WiFi: " + e17.getWifiName());
System.out.println("Bluetooth: " + e17.getBluetoothVersion());
System.out.println("Voltage: " + e17.getVoltage());
System.out.println("GPIO: " + e17.getGpioPins());
System.out.println("Connected: " + e17.isConnected());
System.out.println("--------------------------------");

Esp32 e18 = new Esp32();
e18.setDeviceId(18);
e18.setDeviceName("ESP32-R");
e18.setWifiName("WiFi18");
e18.setBluetoothVersion("4.0");
e18.setVoltage(3.3);
e18.setGpioPins(12);
e18.setConnected(false);

System.out.println("Id: " + e18.getDeviceId());
System.out.println("Name: " + e18.getDeviceName());
System.out.println("WiFi: " + e18.getWifiName());
System.out.println("Bluetooth: " + e18.getBluetoothVersion());
System.out.println("Voltage: " + e18.getVoltage());
System.out.println("GPIO: " + e18.getGpioPins());
System.out.println("Connected: " + e18.isConnected());
System.out.println("--------------------------------");

Esp32 e19 = new Esp32();
e19.setDeviceId(19);
e19.setDeviceName("ESP32-S");
e19.setWifiName("WiFi19");
e19.setBluetoothVersion("5.0");
e19.setVoltage(3.3);
e19.setGpioPins(11);
e19.setConnected(true);

System.out.println("Id: " + e19.getDeviceId());
System.out.println("Name: " + e19.getDeviceName());
System.out.println("WiFi: " + e19.getWifiName());
System.out.println("Bluetooth: " + e19.getBluetoothVersion());
System.out.println("Voltage: " + e19.getVoltage());
System.out.println("GPIO: " + e19.getGpioPins());
System.out.println("Connected: " + e19.isConnected());
System.out.println("--------------------------------");

Esp32 e20 = new Esp32();
e20.setDeviceId(20);
e20.setDeviceName("ESP32-T");
e20.setWifiName("WiFi20");
e20.setBluetoothVersion("4.2");
e20.setVoltage(3.3);
e20.setGpioPins(10);
e20.setConnected(false);

System.out.println("Id: " + e20.getDeviceId());
System.out.println("Name: " + e20.getDeviceName());
System.out.println("WiFi: " + e20.getWifiName());
System.out.println("Bluetooth: " + e20.getBluetoothVersion());
System.out.println("Voltage: " + e20.getVoltage());
System.out.println("GPIO: " + e20.getGpioPins());
System.out.println("Connected: " + e20.isConnected());
System.out.println("--------------------------------");

    }
}