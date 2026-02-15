class TorchLightExecutor {

    public static void main(String[] args) {

        String colour = TorchLight.colour();
        System.out.println(colour);

        String power = TorchLight.powerSource();
        System.out.println(power);

        String lightType = TorchLight.lightSourceType();
        System.out.println(lightType);

        String material = TorchLight.material();
        System.out.println(material);

        String components = TorchLight.includedComponents();
        System.out.println(components);

        String dimensions = TorchLight.productDimensions();
        System.out.println(dimensions);

        String batteryComp = TorchLight.batteryComposition();
        System.out.println(batteryComp);

        String weight = TorchLight.itemWeight();
        System.out.println(weight);

        String water = TorchLight.waterResistance();
        System.out.println(water);

        String brand = TorchLight.brand();
        System.out.println(brand);

        String batteryDesc = TorchLight.batteryDescription();
        System.out.println(batteryDesc);

        String style = TorchLight.style();
        System.out.println(style);

        String finish = TorchLight.finishType();
        System.out.println(finish);

        String wattage = TorchLight.wattage();
        System.out.println(wattage);

        String mounting = TorchLight.mountingType();
        System.out.println(mounting);

        String manufacturer = TorchLight.manufacturer();
        System.out.println(manufacturer);

        String size = TorchLight.size();
        System.out.println(size);

        String model = TorchLight.modelNumber();
        System.out.println(model);

        String asin = TorchLight.asin();
        System.out.println(asin);
    }
}
