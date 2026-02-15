class MonocularTelescopeExecutor {

    public static void main(String[] args) {

        String brand = MonocularTelescope.brand();
        System.out.println(brand);

        String manufacturer = MonocularTelescope.manufacturer();
        System.out.println(manufacturer);

        String model = MonocularTelescope.model();
        System.out.println(model);

        String modelName = MonocularTelescope.modelName();
        System.out.println(modelName);

        String dimensions = MonocularTelescope.productDimensions();
        System.out.println(dimensions);

        String itemModel = MonocularTelescope.itemModelNumber();
        System.out.println(itemModel);

        String devices = MonocularTelescope.compatibleDevices();
        System.out.println(devices);

        int items = MonocularTelescope.numberOfItems();
        System.out.println(items);

        String magnification = MonocularTelescope.maximumMagnification();
        System.out.println(magnification);

        String focalLength = MonocularTelescope.minFocalLength();
        System.out.println(focalLength);

        String battery = MonocularTelescope.batteriesRequired();
        System.out.println(battery);

        String country = MonocularTelescope.countryOfOrigin();
        System.out.println(country);

        String weight = MonocularTelescope.itemWeight();
        System.out.println(weight);
    }
}
