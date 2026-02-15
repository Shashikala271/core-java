class DigitalTemperatureGunExecutor {

    public static void main(String[] args) {

        String brand = DigitalTemperatureGun.brandName();
        System.out.println(brand);

        String colour = DigitalTemperatureGun.colour();
        System.out.println(colour);

        String age = DigitalTemperatureGun.ageRange();
        System.out.println(age);

        String display = DigitalTemperatureGun.displayType();
        System.out.println(display);

        String model = DigitalTemperatureGun.modelName();
        System.out.println(model);

        int length = DigitalTemperatureGun.itemLength();
        System.out.println(length);

        int response = DigitalTemperatureGun.responseTime();
        System.out.println(response);

        String reuse = DigitalTemperatureGun.reusability();
        System.out.println(reuse);

        String style = DigitalTemperatureGun.style();
        System.out.println(style);
    }
}
