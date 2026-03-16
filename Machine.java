class Machine {

    int machineId;
    String machineName;
    String machineType;
    String manufacturer;
    int productionCapacity;
    int powerConsumption;
    double weight;
    String color;
    boolean isAutomatic;
    boolean isOperational;
    String material;
    String modelNumber;
    int manufacturingYear;
    double price;
    String countryOfOrigin;
    int warrantyYears;
    boolean requiresMaintenance;
    String maintenanceSchedule;
    String operatorName;
    String status;

    public Machine(int machineId,String machineName,String machineType,String manufacturer,
    int productionCapacity,int powerConsumption,double weight,String color,
    boolean isAutomatic,boolean isOperational,String material,String modelNumber,
    int manufacturingYear,double price,String countryOfOrigin,int warrantyYears,
    boolean requiresMaintenance,String maintenanceSchedule,String operatorName,String status){

        this.machineId=machineId;
        this.machineName=machineName;
        this.machineType=machineType;
        this.manufacturer=manufacturer;
        this.productionCapacity=productionCapacity;
        this.powerConsumption=powerConsumption;
        this.weight=weight;
        this.color=color;
        this.isAutomatic=isAutomatic;
        this.isOperational=isOperational;
        this.material=material;
        this.modelNumber=modelNumber;
        this.manufacturingYear=manufacturingYear;
        this.price=price;
        this.countryOfOrigin=countryOfOrigin;
        this.warrantyYears=warrantyYears;
        this.requiresMaintenance=requiresMaintenance;
        this.maintenanceSchedule=maintenanceSchedule;
        this.operatorName=operatorName;
        this.status=status;
    }

    public void getMachineDetails(){

        System.out.println("-------");
        System.out.println("Machine Details:");
        System.out.println("machineId : "+this.machineId);
        System.out.println("machineName : "+this.machineName);
        System.out.println("machineType : "+this.machineType);
        System.out.println("manufacturer : "+this.manufacturer);
        System.out.println("productionCapacity : "+this.productionCapacity);
        System.out.println("powerConsumption : "+this.powerConsumption);
        System.out.println("weight : "+this.weight);
        System.out.println("color : "+this.color);
        System.out.println("isAutomatic : "+this.isAutomatic);
        System.out.println("isOperational : "+this.isOperational);
        System.out.println("material : "+this.material);
        System.out.println("modelNumber : "+this.modelNumber);
        System.out.println("manufacturingYear : "+this.manufacturingYear);
        System.out.println("price : "+this.price);
        System.out.println("countryOfOrigin : "+this.countryOfOrigin);
        System.out.println("warrantyYears : "+this.warrantyYears);
        System.out.println("requiresMaintenance : "+this.requiresMaintenance);
        System.out.println("maintenanceSchedule : "+this.maintenanceSchedule);
        System.out.println("operatorName : "+this.operatorName);
        System.out.println("status : "+this.status);
    }
}