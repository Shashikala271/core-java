class Hardware {

    int hardwareId;
    String hardwareName;
    String manufacturer;
    String type;
    String model;
    int manufacturingYear;
    double price;
    String color;
    double weight;
    boolean wireless;
    boolean rechargeable;
    String connectivityType;
    int warrantyYears;
    String compatibility;
    boolean portable;
    String material;
    String countryOfOrigin;
    int rating;
    String usageType;
    String hardwareStatus;

    public Hardware(int hardwareId,String hardwareName,String manufacturer,
    String type,String model,int manufacturingYear,double price,
    String color,double weight,boolean wireless,boolean rechargeable,
    String connectivityType,int warrantyYears,String compatibility,
    boolean portable,String material,String countryOfOrigin,
    int rating,String usageType,String hardwareStatus){

        this.hardwareId=hardwareId;
        this.hardwareName=hardwareName;
        this.manufacturer=manufacturer;
        this.type=type;
        this.model=model;
        this.manufacturingYear=manufacturingYear;
        this.price=price;
        this.color=color;
        this.weight=weight;
        this.wireless=wireless;
        this.rechargeable=rechargeable;
        this.connectivityType=connectivityType;
        this.warrantyYears=warrantyYears;
        this.compatibility=compatibility;
        this.portable=portable;
        this.material=material;
        this.countryOfOrigin=countryOfOrigin;
        this.rating=rating;
        this.usageType=usageType;
        this.hardwareStatus=hardwareStatus;
    }

    public void getHardwareDetails(){

        System.out.println("hardwareId : "+this.hardwareId);
        System.out.println("hardwareName : "+this.hardwareName);
        System.out.println("manufacturer : "+this.manufacturer);
        System.out.println("type : "+this.type);
        System.out.println("model : "+this.model);
        System.out.println("manufacturingYear : "+this.manufacturingYear);
        System.out.println("price : "+this.price);
        System.out.println("color : "+this.color);
        System.out.println("weight : "+this.weight);
        System.out.println("wireless : "+this.wireless);
        System.out.println("rechargeable : "+this.rechargeable);
        System.out.println("connectivityType : "+this.connectivityType);
        System.out.println("warrantyYears : "+this.warrantyYears);
        System.out.println("compatibility : "+this.compatibility);
        System.out.println("portable : "+this.portable);
        System.out.println("material : "+this.material);
        System.out.println("countryOfOrigin : "+this.countryOfOrigin);
        System.out.println("rating : "+this.rating);
        System.out.println("usageType : "+this.usageType);
        System.out.println("hardwareStatus : "+this.hardwareStatus);
    }
}