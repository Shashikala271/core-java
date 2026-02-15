class UPSExecutor {

    public static void main(String[] args) {

        String brand = UPS.brand();
        System.out.println(brand);

        String capacity = UPS.capacity();
        System.out.println(capacity);

        String battery = UPS.batteryType();
        System.out.println(battery);

        String backup = UPS.backupTime();
        System.out.println(backup);

        String input = UPS.inputVoltage();
        System.out.println(input);

        String output = UPS.outputVoltage();
        System.out.println(output);

        String country = UPS.countryOfOrigin();
        System.out.println(country);
    }
}
