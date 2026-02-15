class BluetoothSpeakerExecutor {

    public static void main(String[] args) {

        String brand = BluetoothSpeaker.brand();
        System.out.println(brand);

        String colour = BluetoothSpeaker.colour();
        System.out.println(colour);

        String connectivity = BluetoothSpeaker.connectivity();
        System.out.println(connectivity);

        String battery = BluetoothSpeaker.batteryLife();
        System.out.println(battery);

        String wattage = BluetoothSpeaker.wattage();
        System.out.println(wattage);

        String manufacturer = BluetoothSpeaker.manufacturer();
        System.out.println(manufacturer);

        String country = BluetoothSpeaker.countryOfOrigin();
        System.out.println(country);

        String model = BluetoothSpeaker.modelNumber();
        System.out.println(model);
    }
}
