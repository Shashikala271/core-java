class Factory {

    int factoryId;
    String factoryName;
    String location;
    String city;
    String state;
    String country;
    int totalEmployees;
    int totalMachines;
    String factoryType;
    String productType;
    String openingTime;
    String closingTime;
    boolean hasSafetySystem;
    boolean hasPowerBackup;
    boolean hasAutomation;
    String managerName;
    int establishedYear;
    String contactNumber;
    double dailyProduction;
    double annualRevenue;
	Machine machine;

    public void getFactoryDetails(){

        System.out.println("-------");
        System.out.println("The Factory details : ");
        System.out.println("The factoryName : "+this.factoryName);
        System.out.println("The location : "+this.location);
        System.out.println("The city : "+this.city);
        System.out.println("The state : "+this.state);
        System.out.println("The country : "+this.country);
        System.out.println("The totalEmployees : "+this.totalEmployees);
        System.out.println("The totalMachines : "+this.totalMachines);
        System.out.println("The factoryType : "+this.factoryType);
        System.out.println("The productType : "+this.productType);
        System.out.println("The openingTime : "+this.openingTime);
        System.out.println("The closingTime : "+this.closingTime);
        System.out.println("The hasSafetySystem : "+this.hasSafetySystem);
        System.out.println("The hasPowerBackup : "+this.hasPowerBackup);
        System.out.println("The hasAutomation : "+this.hasAutomation);
        System.out.println("The managerName : "+this.managerName);
        System.out.println("The establishedYear : "+this.establishedYear);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The dailyProduction : "+this.dailyProduction);
        System.out.println("The annualRevenue : "+this.annualRevenue);
		machine.getMachineDetails();
    }
}