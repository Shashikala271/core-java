class Hardware {

    int hardwareId;
    String hardwareName;
    String hardwareType;
    String manufacturer;
    String modelNumber;
    String compatibility;
    int warrantyYears;
    double price;
    double weight;
    String color;
    boolean isWireless;
    boolean isPortable;
    String connectionType;
    String powerConsumption;
    String releaseDate;
    String countryOfOrigin;
    boolean isAvailable;
    int stockQuantity;
    String supplierName;
    String hardwareCategory;

    public void getHardwareDetails(){

        System.out.println("-------");
        System.out.println("The Hardware details : ");
        System.out.println("The hardwareName : "+this.hardwareName);
        System.out.println("The hardwareType : "+this.hardwareType);
        System.out.println("The manufacturer : "+this.manufacturer);
        System.out.println("The modelNumber : "+this.modelNumber);
        System.out.println("The compatibility : "+this.compatibility);
        System.out.println("The warrantyYears : "+this.warrantyYears);
        System.out.println("The price : "+this.price);
        System.out.println("The weight : "+this.weight);
        System.out.println("The color : "+this.color);
        System.out.println("The isWireless : "+this.isWireless);
        System.out.println("The isPortable : "+this.isPortable);
        System.out.println("The connectionType : "+this.connectionType);
        System.out.println("The powerConsumption : "+this.powerConsumption);
        System.out.println("The releaseDate : "+this.releaseDate);
        System.out.println("The countryOfOrigin : "+this.countryOfOrigin);
        System.out.println("The isAvailable : "+this.isAvailable);
        System.out.println("The stockQuantity : "+this.stockQuantity);
        System.out.println("The supplierName : "+this.supplierName);
        System.out.println("The hardwareCategory : "+this.hardwareCategory);
    }
}