class HeatMatExecutor {

    public static void main(String[] args) {

        String material = HeatMat.material();
        System.out.println(material);

        String colour = HeatMat.colour();
        System.out.println(colour);

        String brand = HeatMat.brand();
        System.out.println(brand);

        String dimensions = HeatMat.productDimensions();
        System.out.println(dimensions);

        String shape = HeatMat.shape();
        System.out.println(shape);

        String quantity = HeatMat.netQuantity();
        System.out.println(quantity);

        String manufacturer = HeatMat.manufacturer();
        System.out.println(manufacturer);

        String model = HeatMat.modelNumber();
        System.out.println(model);

        String part = HeatMat.partNumber();
        System.out.println(part);

        String primary = HeatMat.primaryMaterial();
        System.out.println(primary);

        String capacity = HeatMat.capacity();
        System.out.println(capacity);

        String weight = HeatMat.weight();
        System.out.println(weight);

        String country = HeatMat.countryOfOrigin();
        System.out.println(country);
    }
}
