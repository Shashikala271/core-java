class LazyPool {

    int poolId;
    String poolName;
    String poolType;
    double poolLength;
    double poolWidth;
    double poolDepth;
    int maxCapacity;
    String waterTemperature;
    boolean hasWaveSystem;
    boolean hasLifeGuard;
    boolean hasMusicSystem;
    String poolLocation;
    String openingTime;
    String closingTime;
    String maintenanceSchedule;
    String waterSource;
    boolean isHeated;
    String safetyLevel;
    int popularityRank;
    String poolStatus;

    public void getLazyPoolDetails(){

        System.out.println("-------");
        System.out.println("The LazyPool details : ");
        System.out.println("The poolName : "+this.poolName);
        System.out.println("The poolType : "+this.poolType);
        System.out.println("The poolLength : "+this.poolLength);
        System.out.println("The poolWidth : "+this.poolWidth);
        System.out.println("The poolDepth : "+this.poolDepth);
        System.out.println("The maxCapacity : "+this.maxCapacity);
        System.out.println("The waterTemperature : "+this.waterTemperature);
        System.out.println("The hasWaveSystem : "+this.hasWaveSystem);
        System.out.println("The hasLifeGuard : "+this.hasLifeGuard);
        System.out.println("The hasMusicSystem : "+this.hasMusicSystem);
        System.out.println("The poolLocation : "+this.poolLocation);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The maintenanceSchedule : "+this.maintenanceSchedule);
        System.out.println("The waterSource : "+this.waterSource);
        System.out.println("The isHeated : "+this.isHeated);
        System.out.println("The safetyLevel : "+this.safetyLevel);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The poolStatus : "+this.poolStatus);
    }
}