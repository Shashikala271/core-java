class MicrowaveOvenExecutor {

    public static void main(String[] args) {

        String brand = MicrowaveOven.brand();
        System.out.println(brand);

        String capacity = MicrowaveOven.capacity();
        System.out.println(capacity);

        String power = MicrowaveOven.powerOutput();
        System.out.println(power);

        String control = MicrowaveOven.controlType();
        System.out.println(control);

        String material = MicrowaveOven.material();
        System.out.println(material);

        String auto = MicrowaveOven.autoCookMenu();
        System.out.println(auto);

        String country = MicrowaveOven.countryOfOrigin();
        System.out.println(country);
    }
}
