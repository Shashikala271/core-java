class TabletStandExecutor {

    public static void main(String[] args) {

        String brand = TabletStand.brand();
        System.out.println(brand);

        String series = TabletStand.series();
        System.out.println(series);

        String colour = TabletStand.colour();
        System.out.println(colour);

        String form = TabletStand.formFactor();
        System.out.println(form);

        String height = TabletStand.itemHeight();
        System.out.println(height);

        String width = TabletStand.itemWidth();
        System.out.println(width);

        String dimensions = TabletStand.productDimensions();
        System.out.println(dimensions);

        String model = TabletStand.modelNumber();
        System.out.println(model);

        String components = TabletStand.includedComponents();
        System.out.println(components);

        String manufacturer = TabletStand.manufacturer();
        System.out.println(manufacturer);

        String country = TabletStand.countryOfOrigin();
        System.out.println(country);

        String weight = TabletStand.itemWeight();
        System.out.println(weight);
    }
}
