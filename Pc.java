class Pc {

    int pcId;
    String brand;
    String model;
    String processor;
    int ram;
    int storage;
    String operatingSystem;
    String graphicsCard;
    int manufacturingYear;
    double price;
    boolean bluetooth;
    boolean wifi;
    boolean touchscreen;
    int usbPorts;
    String color;
    double weight;
    int warrantyYears;
    String pcType;
    String country;
    String pcStatus;

    Hardware hardware;

    public Pc(int pcId,String brand,String model,String processor,
    int ram,int storage,String operatingSystem,String graphicsCard,
    int manufacturingYear,double price,boolean bluetooth,
    boolean wifi,boolean touchscreen,int usbPorts,String color,
    double weight,int warrantyYears,String pcType,String country,
    String pcStatus,Hardware hardware){

        this.pcId=pcId;
        this.brand=brand;
        this.model=model;
        this.processor=processor;
        this.ram=ram;
        this.storage=storage;
        this.operatingSystem=operatingSystem;
        this.graphicsCard=graphicsCard;
        this.manufacturingYear=manufacturingYear;
        this.price=price;
        this.bluetooth=bluetooth;
        this.wifi=wifi;
        this.touchscreen=touchscreen;
        this.usbPorts=usbPorts;
        this.color=color;
        this.weight=weight;
        this.warrantyYears=warrantyYears;
        this.pcType=pcType;
        this.country=country;
        this.pcStatus=pcStatus;
        this.hardware=hardware;
    }

    public void getPcDetails(){

        System.out.println("pcId : "+this.pcId);
        System.out.println("brand : "+this.brand);
        System.out.println("model : "+this.model);
        System.out.println("processor : "+this.processor);
        System.out.println("ram : "+this.ram);
        System.out.println("storage : "+this.storage);
        System.out.println("operatingSystem : "+this.operatingSystem);
        System.out.println("graphicsCard : "+this.graphicsCard);
        System.out.println("manufacturingYear : "+this.manufacturingYear);
        System.out.println("price : "+this.price);
        System.out.println("bluetooth : "+this.bluetooth);
        System.out.println("wifi : "+this.wifi);
        System.out.println("touchscreen : "+this.touchscreen);
        System.out.println("usbPorts : "+this.usbPorts);
        System.out.println("color : "+this.color);
        System.out.println("weight : "+this.weight);
        System.out.println("warrantyYears : "+this.warrantyYears);
        System.out.println("pcType : "+this.pcType);
        System.out.println("country : "+this.country);
        System.out.println("pcStatus : "+this.pcStatus);

        hardware.getHardwareDetails();
    }
}