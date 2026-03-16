class Universe {

    int universeId;
    String universeName;
    double ageOfUniverse;
    long numberOfGalaxies;
    long numberOfStars;
    long numberOfPlanets;
    String largestGalaxy;
    String smallestGalaxy;
    double expansionRate;
    boolean hasDarkMatter;
    boolean hasDarkEnergy;
    boolean isExpanding;
    String discoveryScientist;
    int discoveryYear;
    String researchOrganization;
    String observationMethod;
    String telescopeUsed;
    String cosmicBackground;
    String dominantEnergyForm;
    String universeStatus;

    Earth earth;

    public Universe(int universeId,String universeName,double ageOfUniverse,
    long numberOfGalaxies,long numberOfStars,long numberOfPlanets,
    String largestGalaxy,String smallestGalaxy,double expansionRate,
    boolean hasDarkMatter,boolean hasDarkEnergy,boolean isExpanding,
    String discoveryScientist,int discoveryYear,String researchOrganization,
    String observationMethod,String telescopeUsed,String cosmicBackground,
    String dominantEnergyForm,String universeStatus,Earth earth){

        this.universeId=universeId;
        this.universeName=universeName;
        this.ageOfUniverse=ageOfUniverse;
        this.numberOfGalaxies=numberOfGalaxies;
        this.numberOfStars=numberOfStars;
        this.numberOfPlanets=numberOfPlanets;
        this.largestGalaxy=largestGalaxy;
        this.smallestGalaxy=smallestGalaxy;
        this.expansionRate=expansionRate;
        this.hasDarkMatter=hasDarkMatter;
        this.hasDarkEnergy=hasDarkEnergy;
        this.isExpanding=isExpanding;
        this.discoveryScientist=discoveryScientist;
        this.discoveryYear=discoveryYear;
        this.researchOrganization=researchOrganization;
        this.observationMethod=observationMethod;
        this.telescopeUsed=telescopeUsed;
        this.cosmicBackground=cosmicBackground;
        this.dominantEnergyForm=dominantEnergyForm;
        this.universeStatus=universeStatus;
        this.earth=earth;
    }

    public void getUniverseDetails(){

        System.out.println("------");
        System.out.println("Universe Details");
        System.out.println("universeId : "+this.universeId);
        System.out.println("universeName : "+this.universeName);
        System.out.println("ageOfUniverse : "+this.ageOfUniverse);
        System.out.println("numberOfGalaxies : "+this.numberOfGalaxies);
        System.out.println("numberOfStars : "+this.numberOfStars);
        System.out.println("numberOfPlanets : "+this.numberOfPlanets);
        System.out.println("largestGalaxy : "+this.largestGalaxy);
        System.out.println("smallestGalaxy : "+this.smallestGalaxy);
        System.out.println("expansionRate : "+this.expansionRate);
        System.out.println("hasDarkMatter : "+this.hasDarkMatter);
        System.out.println("hasDarkEnergy : "+this.hasDarkEnergy);
        System.out.println("isExpanding : "+this.isExpanding);
        System.out.println("discoveryScientist : "+this.discoveryScientist);
        System.out.println("discoveryYear : "+this.discoveryYear);
        System.out.println("researchOrganization : "+this.researchOrganization);
        System.out.println("observationMethod : "+this.observationMethod);
        System.out.println("telescopeUsed : "+this.telescopeUsed);
        System.out.println("cosmicBackground : "+this.cosmicBackground);
        System.out.println("dominantEnergyForm : "+this.dominantEnergyForm);
        System.out.println("universeStatus : "+this.universeStatus);

        earth.getEarthDetails();
    }
}