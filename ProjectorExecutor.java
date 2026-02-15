class ProjectorExecutor {

    public static void main(String[] args) {

        String brand = Projector.brand();
        System.out.println(brand);

        String resolution = Projector.resolution();
        System.out.println(resolution);

        String brightness = Projector.brightness();
        System.out.println(brightness);

        String lamp = Projector.lampLife();
        System.out.println(lamp);

        String connectivity = Projector.connectivity();
        System.out.println(connectivity);

        String weight = Projector.weight();
        System.out.println(weight);

        String country = Projector.countryOfOrigin();
        System.out.println(country);
    }
}
