class LazyPool {

    int poolId;
    String poolName;
    String waterType;
    double poolLength;
    double poolDepth;
    int maxCapacity;
    boolean hasWaveSystem;
    boolean hasSafetyGuards;
    boolean hasLighting;
    String poolLocation;
    String openingTime;
    String closingTime;
    String maintenanceSchedule;
    String waterTemperature;
    int lifeguardCount;
    String poolShape;
    String constructionMaterial;
    int builtYear;
    double maintenanceCost;
    String status;

    public LazyPool(int poolId,String poolName,String waterType,double poolLength,
    double poolDepth,int maxCapacity,boolean hasWaveSystem,boolean hasSafetyGuards,
    boolean hasLighting,String poolLocation,String openingTime,String closingTime,
    String maintenanceSchedule,String waterTemperature,int lifeguardCount,
    String poolShape,String constructionMaterial,int builtYear,
    double maintenanceCost,String status){

        this.poolId=poolId;
        this.poolName=poolName;
        this.waterType=waterType;
        this.poolLength=poolLength;
        this.poolDepth=poolDepth;
        this.maxCapacity=maxCapacity;
        this.hasWaveSystem=hasWaveSystem;
        this.hasSafetyGuards=hasSafetyGuards;
        this.hasLighting=hasLighting;
        this.poolLocation=poolLocation;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.maintenanceSchedule=maintenanceSchedule;
        this.waterTemperature=waterTemperature;
        this.lifeguardCount=lifeguardCount;
        this.poolShape=poolShape;
        this.constructionMaterial=constructionMaterial;
        this.builtYear=builtYear;
        this.maintenanceCost=maintenanceCost;
        this.status=status;
    }

    public void getLazyPoolDetails(){

        System.out.println("------");
        System.out.println("Lazy Pool Details");
        System.out.println("poolId : "+this.poolId);
        System.out.println("poolName : "+this.poolName);
        System.out.println("waterType : "+this.waterType);
        System.out.println("poolLength : "+this.poolLength);
        System.out.println("poolDepth : "+this.poolDepth);
        System.out.println("maxCapacity : "+this.maxCapacity);
        System.out.println("hasWaveSystem : "+this.hasWaveSystem);
        System.out.println("hasSafetyGuards : "+this.hasSafetyGuards);
        System.out.println("hasLighting : "+this.hasLighting);
        System.out.println("poolLocation : "+this.poolLocation);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("maintenanceSchedule : "+this.maintenanceSchedule);
        System.out.println("waterTemperature : "+this.waterTemperature);
        System.out.println("lifeguardCount : "+this.lifeguardCount);
        System.out.println("poolShape : "+this.poolShape);
        System.out.println("constructionMaterial : "+this.constructionMaterial);
        System.out.println("builtYear : "+this.builtYear);
        System.out.println("maintenanceCost : "+this.maintenanceCost);
        System.out.println("status : "+this.status);
    }
}