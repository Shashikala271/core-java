class RoboticsKitsExecutor {

    public static void main(String[] args) {

        String language = RoboticsKits.language();
        System.out.println(language);

        String model = RoboticsKits.modelNumber();
        System.out.println(model);

        String assembly = RoboticsKits.assemblyRequired();
        System.out.println(assembly);

        String batteriesReq = RoboticsKits.batteriesRequired();
        System.out.println(batteriesReq);

        String batteriesInc = RoboticsKits.batteriesIncluded();
        System.out.println(batteriesInc);

        String material = RoboticsKits.materialType();
        System.out.println(material);

        String colour = RoboticsKits.colour();
        System.out.println(colour);

        String dimensions = RoboticsKits.productDimensions();
        System.out.println(dimensions);

        String age = RoboticsKits.recommendedAge();
        System.out.println(age);

        String manufacturer = RoboticsKits.manufacturer();
        System.out.println(manufacturer);

        String country = RoboticsKits.countryOfOrigin();
        System.out.println(country);

        String weight = RoboticsKits.itemWeight();
        System.out.println(weight);
    }
}
