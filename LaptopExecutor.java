class LaptopExecutor {

    public static void main(String[] args) {

        String brand = Laptop.brand();
        System.out.println(brand);

        String model = Laptop.model();
        System.out.println(model);

        String processor = Laptop.processor();
        System.out.println(processor);

        String ram = Laptop.ram();
        System.out.println(ram);

        String storage = Laptop.storage();
        System.out.println(storage);

        String os = Laptop.operatingSystem();
        System.out.println(os);

        String country = Laptop.countryOfOrigin();
        System.out.println(country);
    }
}
