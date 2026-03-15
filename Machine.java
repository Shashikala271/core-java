class Machine {

    int machineId;
    String machineName;
    String machineType;
    String manufacturer;
    String modelNumber;
    String machineCategory;
    double machinePrice;
    double machineWeight;
    String powerRequirement;
    String operatingSystem;
    boolean isAutomatic;
    boolean isPortable;
    boolean isUnderWarranty;
    int warrantyYears;
    String installationDate;
    String lastServiceDate;
    String operatorName;
    String machineStatus;
    int productionCapacity;
    String safetyLevel;

    public void getMachineDetails(){

        System.out.println("-------");
        System.out.println("The Machine details : ");
        System.out.println("The machineName : "+this.machineName);
        System.out.println("The machineType : "+this.machineType);
        System.out.println("The manufacturer : "+this.manufacturer);
        System.out.println("The modelNumber : "+this.modelNumber);
        System.out.println("The machineCategory : "+this.machineCategory);
        System.out.println("The machinePrice : "+this.machinePrice);
        System.out.println("The machineWeight : "+this.machineWeight);
        System.out.println("The powerRequirement : "+this.powerRequirement);
        System.out.println("The operatingSystem : "+this.operatingSystem);
        System.out.println("The isAutomatic : "+this.isAutomatic);
        System.out.println("The isPortable : "+this.isPortable);
        System.out.println("The isUnderWarranty : "+this.isUnderWarranty);
        System.out.println("The warrantyYears : "+this.warrantyYears);
        System.out.println("The installationDate : "+this.installationDate);
        System.out.println("The lastServiceDate : "+this.lastServiceDate);
        System.out.println("The operatorName : "+this.operatorName);
        System.out.println("The machineStatus : "+this.machineStatus);
        System.out.println("The productionCapacity : "+this.productionCapacity);
        System.out.println("The safetyLevel : "+this.safetyLevel);
    }
}