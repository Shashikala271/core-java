class FactoryMachineRunner {

    public static void main(String[] machineinfo) {

        Factory factory = new Factory();

        factory.factoryId = 1;
        factory.factoryName = "ABC Manufacturing";
        factory.location = "Industrial Area";
        factory.city = "Bangalore";
        factory.state = "Karnataka";
        factory.country = "India";
        factory.totalEmployees = 300;
        factory.totalMachines = 120;
        factory.factoryType = "Automobile";
        factory.productType = "Car Parts";
        factory.openingTime = "8 AM";
        factory.closingTime = "8 PM";
        factory.hasSafetySystem = true;
        factory.hasPowerBackup = true;
        factory.hasAutomation = true;
        factory.managerName = "Ramesh";
        factory.establishedYear = 2005;
        factory.contactNumber = "9876543210";
        factory.dailyProduction = 5000;
        factory.annualRevenue = 80000000;

        


        Machine machine = new Machine();
        factory.machine=machine;
        machine.machineId = 101;
        machine.machineName = "CNC Machine";
        machine.machineType = "Cutting";
        machine.manufacturer = "Bosch";
        machine.modelNumber = "CNC-500";
        machine.machineCategory = "Industrial";
        machine.machinePrice = 1500000;
        machine.machineWeight = 1200;
        machine.powerRequirement = "440V";
        machine.operatingSystem = "Embedded";
        machine.isAutomatic = true;
        machine.isPortable = false;
        machine.isUnderWarranty = true;
        machine.warrantyYears = 3;
        machine.installationDate = "2023";
        machine.lastServiceDate = "2025";
        machine.operatorName = "Suresh";
        machine.machineStatus = "Running";
        machine.productionCapacity = 200;
        machine.safetyLevel = "High";

        factory.getFactoryDetails();
    }
}