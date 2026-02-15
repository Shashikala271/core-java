class CameraExecutor {

    public static void main(String[] args) {

        String brand = Camera.brand();
        System.out.println(brand);

        String model = Camera.model();
        System.out.println(model);

        String resolution = Camera.resolution();
        System.out.println(resolution);

        String lens = Camera.lensType();
        System.out.println(lens);

        String connectivity = Camera.connectivity();
        System.out.println(connectivity);

        String battery = Camera.batteryType();
        System.out.println(battery);

        String country = Camera.countryOfOrigin();
        System.out.println(country);
    }
}
