class Tv {

    int tvId;
    String brand;
    String model;
    int screenSize;
    String resolution;
    String displayType;
    double price;
    int warrantyYears;
    String operatingSystem;
    boolean isSmartTv;
    boolean hasWifi;
    boolean hasBluetooth;
    boolean supportsApps;
    int hdmiPorts;
    int usbPorts;
    String soundSystem;
    String color;
    String manufacturerCountry;
    String energyRating;
    String tvStatus;

    Channel channel;

    public Tv(int tvId,String brand,String model,int screenSize,
    String resolution,String displayType,double price,int warrantyYears,
    String operatingSystem,boolean isSmartTv,boolean hasWifi,
    boolean hasBluetooth,boolean supportsApps,int hdmiPorts,
    int usbPorts,String soundSystem,String color,
    String manufacturerCountry,String energyRating,String tvStatus,
    Channel channel){

        this.tvId=tvId;
        this.brand=brand;
        this.model=model;
        this.screenSize=screenSize;
        this.resolution=resolution;
        this.displayType=displayType;
        this.price=price;
        this.warrantyYears=warrantyYears;
        this.operatingSystem=operatingSystem;
        this.isSmartTv=isSmartTv;
        this.hasWifi=hasWifi;
        this.hasBluetooth=hasBluetooth;
        this.supportsApps=supportsApps;
        this.hdmiPorts=hdmiPorts;
        this.usbPorts=usbPorts;
        this.soundSystem=soundSystem;
        this.color=color;
        this.manufacturerCountry=manufacturerCountry;
        this.energyRating=energyRating;
        this.tvStatus=tvStatus;
        this.channel=channel;
    }

    public void getTvDetails(){

        System.out.println("------");
        System.out.println("TV Details");
        System.out.println("tvId : "+this.tvId);
        System.out.println("brand : "+this.brand);
        System.out.println("model : "+this.model);
        System.out.println("screenSize : "+this.screenSize);
        System.out.println("resolution : "+this.resolution);
        System.out.println("displayType : "+this.displayType);
        System.out.println("price : "+this.price);
        System.out.println("warrantyYears : "+this.warrantyYears);
        System.out.println("operatingSystem : "+this.operatingSystem);
        System.out.println("isSmartTv : "+this.isSmartTv);
        System.out.println("hasWifi : "+this.hasWifi);
        System.out.println("hasBluetooth : "+this.hasBluetooth);
        System.out.println("supportsApps : "+this.supportsApps);
        System.out.println("hdmiPorts : "+this.hdmiPorts);
        System.out.println("usbPorts : "+this.usbPorts);
        System.out.println("soundSystem : "+this.soundSystem);
        System.out.println("color : "+this.color);
        System.out.println("manufacturerCountry : "+this.manufacturerCountry);
        System.out.println("energyRating : "+this.energyRating);
        System.out.println("tvStatus : "+this.tvStatus);

        channel.getChannelDetails();
    }
}