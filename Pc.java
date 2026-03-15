
class Pc {

    int pcId;
    String pcName;
    String processor;
    int ramSize;
    int storageSize;
    String storageType;
    String graphicsCard;
    String motherboard;
    String operatingSystem;
    double price;
    String brand;
    String model;
    int warrantyYears;
    boolean isGamingPc;
    boolean isPortable;
    String color;
    double weight;
    String releaseYear;
    boolean isAvailable;
    String manufacturer;
	Hardware hardware;

    public void getPcDetails(){

        System.out.println("-------");
        System.out.println("The Pc details : ");
        System.out.println("The pcName : "+this.pcName);
        System.out.println("The processor : "+this.processor);
        System.out.println("The ramSize : "+this.ramSize);
        System.out.println("The storageSize : "+this.storageSize);
        System.out.println("The storageType : "+this.storageType);
        System.out.println("The graphicsCard : "+this.graphicsCard);
        System.out.println("The motherboard : "+this.motherboard);
        System.out.println("The operatingSystem : "+this.operatingSystem);
        System.out.println("The price : "+this.price);
        System.out.println("The brand : "+this.brand);
        System.out.println("The model : "+this.model);
        System.out.println("The warrantyYears : "+this.warrantyYears);
        System.out.println("The isGamingPc : "+this.isGamingPc);
        System.out.println("The isPortable : "+this.isPortable);
        System.out.println("The color : "+this.color);
        System.out.println("The weight : "+this.weight);
        System.out.println("The releaseYear : "+this.releaseYear);
        System.out.println("The isAvailable : "+this.isAvailable);
        System.out.println("The manufacturer : "+this.manufacturer);
		
		hardware.getHardwareDetails();
    }
}







