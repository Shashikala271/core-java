class Earth {

    int planetId;
    String planetName;
    String galaxyName;
    String solarSystem;
    double ageOfEarth;
    double diameter;
    double mass;
    int numberOfContinents;
    int numberOfOceans;
    boolean hasLife;
    boolean hasAtmosphere;
    boolean hasWater;
    String largestContinent;
    String largestOcean;
    int population;
    String planetType;
    String rotationPeriod;
    String revolutionPeriod;
    String naturalSatellite;
    String planetStatus;

    public void getEarthDetails(){

        System.out.println("-------");
        System.out.println("The Earth details : ");
        System.out.println("The planetName : "+this.planetName);
        System.out.println("The galaxyName : "+this.galaxyName);
        System.out.println("The solarSystem : "+this.solarSystem);
        System.out.println("The ageOfEarth : "+this.ageOfEarth);
        System.out.println("The diameter : "+this.diameter);
        System.out.println("The mass : "+this.mass);
        System.out.println("The numberOfContinents : "+this.numberOfContinents);
        System.out.println("The numberOfOceans : "+this.numberOfOceans);
        System.out.println("The hasLife : "+this.hasLife);
        System.out.println("The hasAtmosphere : "+this.hasAtmosphere);
        System.out.println("The hasWater : "+this.hasWater);
        System.out.println("The largestContinent : "+this.largestContinent);
        System.out.println("The largestOcean : "+this.largestOcean);
        System.out.println("The population : "+this.population);
        System.out.println("The planetType : "+this.planetType);
        System.out.println("The rotationPeriod : "+this.rotationPeriod);
        System.out.println("The revolutionPeriod : "+this.revolutionPeriod);
        System.out.println("The naturalSatellite : "+this.naturalSatellite);
        System.out.println("The planetStatus : "+this.planetStatus);
    }
}