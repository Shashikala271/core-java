class Factory {

    int factoryId;
    String factoryName;
    String location;
    String city;
    String state;
    String country;
    int totalBuildings;
    int totalMachines;
    int totalEmployees;
    int productionUnits;
    String openingTime;
    String closingTime;
    boolean hasWarehouse;
    boolean hasCanteen;
    boolean hasSafetySystem;
    boolean hasPowerBackup;
    String ownerName;
    int establishedYear;
    String contactNumber;
    double annualProductionValue;

    Machine machine;

    public Factory(int factoryId,String factoryName,String location,String city,
    String state,String country,int totalBuildings,int totalMachines,int totalEmployees,
    int productionUnits,String openingTime,String closingTime,boolean hasWarehouse,
    boolean hasCanteen,boolean hasSafetySystem,boolean hasPowerBackup,
    String ownerName,int establishedYear,String contactNumber,
    double annualProductionValue,Machine machine){

        this.factoryId=factoryId;
        this.factoryName=factoryName;
        this.location=location;
        this.city=city;
        this.state=state;
        this.country=country;
        this.totalBuildings=totalBuildings;
        this.totalMachines=totalMachines;
        this.totalEmployees=totalEmployees;
        this.productionUnits=productionUnits;
        this.openingTime=openingTime;
        this.closingTime=closingTime;
        this.hasWarehouse=hasWarehouse;
        this.hasCanteen=hasCanteen;
        this.hasSafetySystem=hasSafetySystem;
        this.hasPowerBackup=hasPowerBackup;
        this.ownerName=ownerName;
        this.establishedYear=establishedYear;
        this.contactNumber=contactNumber;
        this.annualProductionValue=annualProductionValue;
        this.machine=machine;
    }

    public void getFactoryDetails(){

        System.out.println("-------");
        System.out.println("Factory Details:");
        System.out.println("factoryId : "+this.factoryId);
        System.out.println("factoryName : "+this.factoryName);
        System.out.println("location : "+this.location);
        System.out.println("city : "+this.city);
        System.out.println("state : "+this.state);
        System.out.println("country : "+this.country);
        System.out.println("totalBuildings : "+this.totalBuildings);
        System.out.println("totalMachines : "+this.totalMachines);
        System.out.println("totalEmployees : "+this.totalEmployees);
        System.out.println("productionUnits : "+this.productionUnits);
        System.out.println("openingTime : "+this.openingTime);
        System.out.println("closingTime : "+this.closingTime);
        System.out.println("hasWarehouse : "+this.hasWarehouse);
        System.out.println("hasCanteen : "+this.hasCanteen);
        System.out.println("hasSafetySystem : "+this.hasSafetySystem);
        System.out.println("hasPowerBackup : "+this.hasPowerBackup);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("contactNumber : "+this.contactNumber);
        System.out.println("annualProductionValue : "+this.annualProductionValue);

        machine.getMachineDetails();
    }
}