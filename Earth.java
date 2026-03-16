class Earth {

    int planetId;
    String planetName;
    double diameter;
    double mass;
    double gravity;
    double surfaceArea;
    double landArea;
    double waterArea;
    int population;
    int numberOfCountries;
    boolean hasLife;
    boolean hasWater;
    boolean hasAtmosphere;
    String atmosphereComposition;
    double averageTemperature;
    int numberOfOceans;
    int numberOfContinents;
    String galaxyName;
    String solarSystemName;
    String planetStatus;

    public Earth(int planetId,String planetName,double diameter,double mass,
    double gravity,double surfaceArea,double landArea,double waterArea,
    int population,int numberOfCountries,boolean hasLife,boolean hasWater,
    boolean hasAtmosphere,String atmosphereComposition,double averageTemperature,
    int numberOfOceans,int numberOfContinents,String galaxyName,
    String solarSystemName,String planetStatus){

        this.planetId=planetId;
        this.planetName=planetName;
        this.diameter=diameter;
        this.mass=mass;
        this.gravity=gravity;
        this.surfaceArea=surfaceArea;
        this.landArea=landArea;
        this.waterArea=waterArea;
        this.population=population;
        this.numberOfCountries=numberOfCountries;
        this.hasLife=hasLife;
        this.hasWater=hasWater;
        this.hasAtmosphere=hasAtmosphere;
        this.atmosphereComposition=atmosphereComposition;
        this.averageTemperature=averageTemperature;
        this.numberOfOceans=numberOfOceans;
        this.numberOfContinents=numberOfContinents;
        this.galaxyName=galaxyName;
        this.solarSystemName=solarSystemName;
        this.planetStatus=planetStatus;
    }

    public void getEarthDetails(){

        System.out.println("------");
        System.out.println("Earth Details");
        System.out.println("planetId : "+this.planetId);
        System.out.println("planetName : "+this.planetName);
        System.out.println("diameter : "+this.diameter);
        System.out.println("mass : "+this.mass);
        System.out.println("gravity : "+this.gravity);
        System.out.println("surfaceArea : "+this.surfaceArea);
        System.out.println("landArea : "+this.landArea);
        System.out.println("waterArea : "+this.waterArea);
        System.out.println("population : "+this.population);
        System.out.println("numberOfCountries : "+this.numberOfCountries);
        System.out.println("hasLife : "+this.hasLife);
        System.out.println("hasWater : "+this.hasWater);
        System.out.println("hasAtmosphere : "+this.hasAtmosphere);
        System.out.println("atmosphereComposition : "+this.atmosphereComposition);
        System.out.println("averageTemperature : "+this.averageTemperature);
        System.out.println("numberOfOceans : "+this.numberOfOceans);
        System.out.println("numberOfContinents : "+this.numberOfContinents);
        System.out.println("galaxyName : "+this.galaxyName);
        System.out.println("solarSystemName : "+this.solarSystemName);
        System.out.println("planetStatus : "+this.planetStatus);
    }
}