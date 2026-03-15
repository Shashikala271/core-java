class Universe {

    int universeId;
    String universeName;
    double ageOfUniverse;
    String discoveredBy;
    String galaxyType;
    int totalGalaxies;
    long totalStars;
    long totalPlanets;
    boolean hasBlackHoles;
    boolean hasDarkMatter;
    boolean hasDarkEnergy;
    String largestGalaxy;
    String nearestGalaxy;
    String expansionTheory;
    String famousScientist;
    String observationMethod;
    String researchOrganization;
    int discoveryYear;
    String universeShape;
    String universeStatus;
	Earth earth;

    public void getUniverseDetails(){

        System.out.println("-------");
        System.out.println("The Universe details : ");
        System.out.println("The universeName : "+this.universeName);
        System.out.println("The ageOfUniverse : "+this.ageOfUniverse);
        System.out.println("The discoveredBy : "+this.discoveredBy);
        System.out.println("The galaxyType : "+this.galaxyType);
        System.out.println("The totalGalaxies : "+this.totalGalaxies);
        System.out.println("The totalStars : "+this.totalStars);
        System.out.println("The totalPlanets : "+this.totalPlanets);
        System.out.println("The hasBlackHoles : "+this.hasBlackHoles);
        System.out.println("The hasDarkMatter : "+this.hasDarkMatter);
        System.out.println("The hasDarkEnergy : "+this.hasDarkEnergy);
        System.out.println("The largestGalaxy : "+this.largestGalaxy);
        System.out.println("The nearestGalaxy : "+this.nearestGalaxy);
        System.out.println("The expansionTheory : "+this.expansionTheory);
        System.out.println("The famousScientist : "+this.famousScientist);
        System.out.println("The observationMethod : "+this.observationMethod);
        System.out.println("The researchOrganization : "+this.researchOrganization);
        System.out.println("The discoveryYear : "+this.discoveryYear);
        System.out.println("The universeShape : "+this.universeShape);
        System.out.println("The universeStatus : "+this.universeStatus);
		earth.getEarthDetails();
    }
}