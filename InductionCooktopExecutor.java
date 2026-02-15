class InductionCooktopExecutor {

    public static void main(String[] args) {

        String brand = InductionCooktop.brand();
        System.out.println(brand);

        String power = InductionCooktop.power();
        System.out.println(power);

        String control = InductionCooktop.controlType();
        System.out.println(control);

        String menu = InductionCooktop.presetMenus();
        System.out.println(menu);

        String voltage = InductionCooktop.voltage();
        System.out.println(voltage);

        String material = InductionCooktop.material();
        System.out.println(material);

        String country = InductionCooktop.countryOfOrigin();
        System.out.println(country);
    }
}
