class PhoneSettingsRunner {

    public static void main(String[] phone) {

        System.out.println("Started with Encapsulation.............");

        PhoneSettings p1 = new PhoneSettings();
        p1.setSettingId(1);
        p1.setSettingName("Display");
        p1.setMode("Dark");
        p1.setBrightnessLevel(80);
        p1.setNetworkType("4G");
        p1.setVolumeLevel(50);
        p1.setWifiEnabled(true);

        System.out.println("Id: " + p1.getSettingId());
        System.out.println("Name: " + p1.getSettingName());
        System.out.println("Mode: " + p1.getMode());
        System.out.println("Brightness: " + p1.getBrightnessLevel());
        System.out.println("Network: " + p1.getNetworkType());
        System.out.println("Volume: " + p1.getVolumeLevel());
        System.out.println("WiFi: " + p1.isWifiEnabled());
        System.out.println("--------------------------------");

        PhoneSettings p2 = new PhoneSettings();
        p2.setSettingId(2);
        p2.setSettingName("Sound");
        p2.setMode("Normal");
        p2.setBrightnessLevel(60);
        p2.setNetworkType("5G");
        p2.setVolumeLevel(70);
        p2.setWifiEnabled(false);

        System.out.println("Id: " + p2.getSettingId());
        System.out.println("Name: " + p2.getSettingName());
        System.out.println("Mode: " + p2.getMode());
        System.out.println("Brightness: " + p2.getBrightnessLevel());
        System.out.println("Network: " + p2.getNetworkType());
        System.out.println("Volume: " + p2.getVolumeLevel());
        System.out.println("WiFi: " + p2.isWifiEnabled());
        System.out.println("--------------------------------");

        PhoneSettings p3 = new PhoneSettings();
        p3.setSettingId(3);
        p3.setSettingName("Battery");
        p3.setMode("Saver");
        p3.setBrightnessLevel(40);
        p3.setNetworkType("4G");
        p3.setVolumeLevel(30);
        p3.setWifiEnabled(true);

        System.out.println("Id: " + p3.getSettingId());
        System.out.println("Name: " + p3.getSettingName());
        System.out.println("Mode: " + p3.getMode());
        System.out.println("Brightness: " + p3.getBrightnessLevel());
        System.out.println("Network: " + p3.getNetworkType());
        System.out.println("Volume: " + p3.getVolumeLevel());
        System.out.println("WiFi: " + p3.isWifiEnabled());
        System.out.println("--------------------------------");

        PhoneSettings p4 = new PhoneSettings();
        p4.setSettingId(4);
        p4.setSettingName("Network");
        p4.setMode("Airplane");
        p4.setBrightnessLevel(20);
        p4.setNetworkType("None");
        p4.setVolumeLevel(10);
        p4.setWifiEnabled(false);

        System.out.println("Id: " + p4.getSettingId());
        System.out.println("Name: " + p4.getSettingName());
        System.out.println("Mode: " + p4.getMode());
        System.out.println("Brightness: " + p4.getBrightnessLevel());
        System.out.println("Network: " + p4.getNetworkType());
        System.out.println("Volume: " + p4.getVolumeLevel());
        System.out.println("WiFi: " + p4.isWifiEnabled());
        System.out.println("--------------------------------");

        PhoneSettings p5 = new PhoneSettings();
        p5.setSettingId(5);
        p5.setSettingName("Connectivity");
        p5.setMode("Normal");
        p5.setBrightnessLevel(75);
        p5.setNetworkType("5G");
        p5.setVolumeLevel(60);
        p5.setWifiEnabled(true);

        System.out.println("Id: " + p5.getSettingId());
        System.out.println("Name: " + p5.getSettingName());
        System.out.println("Mode: " + p5.getMode());
        System.out.println("Brightness: " + p5.getBrightnessLevel());
        System.out.println("Network: " + p5.getNetworkType());
        System.out.println("Volume: " + p5.getVolumeLevel());
        System.out.println("WiFi: " + p5.isWifiEnabled());
        System.out.println("--------------------------------");
PhoneSettings p6 = new PhoneSettings();
p6.setSettingId(6);
p6.setSettingName("Security");
p6.setMode("Lock");
p6.setBrightnessLevel(65);
p6.setNetworkType("4G");
p6.setVolumeLevel(55);
p6.setWifiEnabled(true);

System.out.println("Id: " + p6.getSettingId());
System.out.println("Name: " + p6.getSettingName());
System.out.println("Mode: " + p6.getMode());
System.out.println("Brightness: " + p6.getBrightnessLevel());
System.out.println("Network: " + p6.getNetworkType());
System.out.println("Volume: " + p6.getVolumeLevel());
System.out.println("WiFi: " + p6.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p7 = new PhoneSettings();
p7.setSettingId(7);
p7.setSettingName("Bluetooth");
p7.setMode("On");
p7.setBrightnessLevel(70);
p7.setNetworkType("5G");
p7.setVolumeLevel(65);
p7.setWifiEnabled(false);

System.out.println("Id: " + p7.getSettingId());
System.out.println("Name: " + p7.getSettingName());
System.out.println("Mode: " + p7.getMode());
System.out.println("Brightness: " + p7.getBrightnessLevel());
System.out.println("Network: " + p7.getNetworkType());
System.out.println("Volume: " + p7.getVolumeLevel());
System.out.println("WiFi: " + p7.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p8 = new PhoneSettings();
p8.setSettingId(8);
p8.setSettingName("Hotspot");
p8.setMode("On");
p8.setBrightnessLevel(60);
p8.setNetworkType("4G");
p8.setVolumeLevel(50);
p8.setWifiEnabled(true);

System.out.println("Id: " + p8.getSettingId());
System.out.println("Name: " + p8.getSettingName());
System.out.println("Mode: " + p8.getMode());
System.out.println("Brightness: " + p8.getBrightnessLevel());
System.out.println("Network: " + p8.getNetworkType());
System.out.println("Volume: " + p8.getVolumeLevel());
System.out.println("WiFi: " + p8.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p9 = new PhoneSettings();
p9.setSettingId(9);
p9.setSettingName("Display");
p9.setMode("Light");
p9.setBrightnessLevel(85);
p9.setNetworkType("5G");
p9.setVolumeLevel(75);
p9.setWifiEnabled(true);

System.out.println("Id: " + p9.getSettingId());
System.out.println("Name: " + p9.getSettingName());
System.out.println("Mode: " + p9.getMode());
System.out.println("Brightness: " + p9.getBrightnessLevel());
System.out.println("Network: " + p9.getNetworkType());
System.out.println("Volume: " + p9.getVolumeLevel());
System.out.println("WiFi: " + p9.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p10 = new PhoneSettings();
p10.setSettingId(10);
p10.setSettingName("Sound");
p10.setMode("Silent");
p10.setBrightnessLevel(50);
p10.setNetworkType("4G");
p10.setVolumeLevel(20);
p10.setWifiEnabled(false);

System.out.println("Id: " + p10.getSettingId());
System.out.println("Name: " + p10.getSettingName());
System.out.println("Mode: " + p10.getMode());
System.out.println("Brightness: " + p10.getBrightnessLevel());
System.out.println("Network: " + p10.getNetworkType());
System.out.println("Volume: " + p10.getVolumeLevel());
System.out.println("WiFi: " + p10.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p11 = new PhoneSettings();
p11.setSettingId(11);
p11.setSettingName("Battery");
p11.setMode("UltraSaver");
p11.setBrightnessLevel(30);
p11.setNetworkType("3G");
p11.setVolumeLevel(25);
p11.setWifiEnabled(false);

System.out.println("Id: " + p11.getSettingId());
System.out.println("Name: " + p11.getSettingName());
System.out.println("Mode: " + p11.getMode());
System.out.println("Brightness: " + p11.getBrightnessLevel());
System.out.println("Network: " + p11.getNetworkType());
System.out.println("Volume: " + p11.getVolumeLevel());
System.out.println("WiFi: " + p11.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p12 = new PhoneSettings();
p12.setSettingId(12);
p12.setSettingName("Network");
p12.setMode("Roaming");
p12.setBrightnessLevel(55);
p12.setNetworkType("4G");
p12.setVolumeLevel(45);
p12.setWifiEnabled(true);

System.out.println("Id: " + p12.getSettingId());
System.out.println("Name: " + p12.getSettingName());
System.out.println("Mode: " + p12.getMode());
System.out.println("Brightness: " + p12.getBrightnessLevel());
System.out.println("Network: " + p12.getNetworkType());
System.out.println("Volume: " + p12.getVolumeLevel());
System.out.println("WiFi: " + p12.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p13 = new PhoneSettings();
p13.setSettingId(13);
p13.setSettingName("Privacy");
p13.setMode("Secure");
p13.setBrightnessLevel(65);
p13.setNetworkType("5G");
p13.setVolumeLevel(60);
p13.setWifiEnabled(true);

System.out.println("Id: " + p13.getSettingId());
System.out.println("Name: " + p13.getSettingName());
System.out.println("Mode: " + p13.getMode());
System.out.println("Brightness: " + p13.getBrightnessLevel());
System.out.println("Network: " + p13.getNetworkType());
System.out.println("Volume: " + p13.getVolumeLevel());
System.out.println("WiFi: " + p13.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p14 = new PhoneSettings();
p14.setSettingId(14);
p14.setSettingName("Accessibility");
p14.setMode("Assist");
p14.setBrightnessLevel(70);
p14.setNetworkType("4G");
p14.setVolumeLevel(65);
p14.setWifiEnabled(false);

System.out.println("Id: " + p14.getSettingId());
System.out.println("Name: " + p14.getSettingName());
System.out.println("Mode: " + p14.getMode());
System.out.println("Brightness: " + p14.getBrightnessLevel());
System.out.println("Network: " + p14.getNetworkType());
System.out.println("Volume: " + p14.getVolumeLevel());
System.out.println("WiFi: " + p14.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p15 = new PhoneSettings();
p15.setSettingId(15);
p15.setSettingName("Storage");
p15.setMode("Manage");
p15.setBrightnessLevel(60);
p15.setNetworkType("5G");
p15.setVolumeLevel(55);
p15.setWifiEnabled(true);

System.out.println("Id: " + p15.getSettingId());
System.out.println("Name: " + p15.getSettingName());
System.out.println("Mode: " + p15.getMode());
System.out.println("Brightness: " + p15.getBrightnessLevel());
System.out.println("Network: " + p15.getNetworkType());
System.out.println("Volume: " + p15.getVolumeLevel());
System.out.println("WiFi: " + p15.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p16 = new PhoneSettings();
p16.setSettingId(16);
p16.setSettingName("Location");
p16.setMode("On");
p16.setBrightnessLevel(75);
p16.setNetworkType("4G");
p16.setVolumeLevel(70);
p16.setWifiEnabled(true);

System.out.println("Id: " + p16.getSettingId());
System.out.println("Name: " + p16.getSettingName());
System.out.println("Mode: " + p16.getMode());
System.out.println("Brightness: " + p16.getBrightnessLevel());
System.out.println("Network: " + p16.getNetworkType());
System.out.println("Volume: " + p16.getVolumeLevel());
System.out.println("WiFi: " + p16.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p17 = new PhoneSettings();
p17.setSettingId(17);
p17.setSettingName("Accounts");
p17.setMode("Sync");
p17.setBrightnessLevel(80);
p17.setNetworkType("5G");
p17.setVolumeLevel(75);
p17.setWifiEnabled(false);

System.out.println("Id: " + p17.getSettingId());
System.out.println("Name: " + p17.getSettingName());
System.out.println("Mode: " + p17.getMode());
System.out.println("Brightness: " + p17.getBrightnessLevel());
System.out.println("Network: " + p17.getNetworkType());
System.out.println("Volume: " + p17.getVolumeLevel());
System.out.println("WiFi: " + p17.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p18 = new PhoneSettings();
p18.setSettingId(18);
p18.setSettingName("Notifications");
p18.setMode("Alert");
p18.setBrightnessLevel(65);
p18.setNetworkType("4G");
p18.setVolumeLevel(60);
p18.setWifiEnabled(true);

System.out.println("Id: " + p18.getSettingId());
System.out.println("Name: " + p18.getSettingName());
System.out.println("Mode: " + p18.getMode());
System.out.println("Brightness: " + p18.getBrightnessLevel());
System.out.println("Network: " + p18.getNetworkType());
System.out.println("Volume: " + p18.getVolumeLevel());
System.out.println("WiFi: " + p18.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p19 = new PhoneSettings();
p19.setSettingId(19);
p19.setSettingName("Updates");
p19.setMode("Auto");
p19.setBrightnessLevel(70);
p19.setNetworkType("5G");
p19.setVolumeLevel(65);
p19.setWifiEnabled(true);

System.out.println("Id: " + p19.getSettingId());
System.out.println("Name: " + p19.getSettingName());
System.out.println("Mode: " + p19.getMode());
System.out.println("Brightness: " + p19.getBrightnessLevel());
System.out.println("Network: " + p19.getNetworkType());
System.out.println("Volume: " + p19.getVolumeLevel());
System.out.println("WiFi: " + p19.isWifiEnabled());
System.out.println("--------------------------------");

PhoneSettings p20 = new PhoneSettings();
p20.setSettingId(20);
p20.setSettingName("Backup");
p20.setMode("Cloud");
p20.setBrightnessLevel(60);
p20.setNetworkType("4G");
p20.setVolumeLevel(55);
p20.setWifiEnabled(false);

System.out.println("Id: " + p20.getSettingId());
System.out.println("Name: " + p20.getSettingName());
System.out.println("Mode: " + p20.getMode());
System.out.println("Brightness: " + p20.getBrightnessLevel());
System.out.println("Network: " + p20.getNetworkType());
System.out.println("Volume: " + p20.getVolumeLevel());
System.out.println("WiFi: " + p20.isWifiEnabled());
System.out.println("--------------------------------");
    }
}