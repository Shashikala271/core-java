class KeyboardExecutor {

    public static void main(String[] args) {

        String brand = Keyboard.brand();
        System.out.println(brand);

        String type = Keyboard.type();
        System.out.println(type);

        String connectivity = Keyboard.connectivity();
        System.out.println(connectivity);

        String backlight = Keyboard.backlight();
        System.out.println(backlight);

        String keys = Keyboard.keyCount();
        System.out.println(keys);

        String material = Keyboard.material();
        System.out.println(material);

        String country = Keyboard.countryOfOrigin();
        System.out.println(country);
    }
}
