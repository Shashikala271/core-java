class GamingMouseExecutor {

    public static void main(String[] args) {

        String brand = GamingMouse.brand();
        System.out.println(brand);

        String colour = GamingMouse.colour();
        System.out.println(colour);

        String connectivity = GamingMouse.connectivity();
        System.out.println(connectivity);

        String dpi = GamingMouse.dpi();
        System.out.println(dpi);

        int buttons = GamingMouse.numberOfButtons();
        System.out.println(buttons);

        String manufacturer = GamingMouse.manufacturer();
        System.out.println(manufacturer);

        String country = GamingMouse.countryOfOrigin();
        System.out.println(country);
    }
}
