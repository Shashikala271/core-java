class DoorCloserExecutor {

    public static void main(String[] args) {

        String weight = DoorCloser.itemWeight();
        System.out.println(weight);

        String installation = DoorCloser.installationType();
        System.out.println(installation);

        String manufacturer = DoorCloser.manufacturer();
        System.out.println(manufacturer);

        String country = DoorCloser.countryOfOrigin();
        System.out.println(country);

        String model = DoorCloser.modelNumber();
        System.out.println(model);

        String dimensions = DoorCloser.productDimensions();
        System.out.println(dimensions);

        String asin = DoorCloser.asin();
        System.out.println(asin);
    }
}
