class Tv {

    int tvId;
    String brandName;
    String modelName;
    int screenSize;
    String displayType;
    String resolution;
    boolean isSmartTv;
    boolean hasWifi;
    boolean hasBluetooth;
    int numberOfHdmiPorts;
    int numberOfUsbPorts;
    String operatingSystem;
    double price;
    int warrantyYears;
    String color;
    String soundSystem;
    boolean hasVoiceControl;
    String manufacturerCountry;
    int releaseYear;
    String energyRating;
	Channel channel;
	

    public void getTvDetails(){

        System.out.println("-------");
        System.out.println("The TV details : ");
        System.out.println("The brandName : "+this.brandName);
        System.out.println("The modelName : "+this.modelName);
        System.out.println("The screenSize : "+this.screenSize);
        System.out.println("The displayType : "+this.displayType);
        System.out.println("The resolution : "+this.resolution);
        System.out.println("The isSmartTv : "+this.isSmartTv);
        System.out.println("The hasWifi : "+this.hasWifi);
        System.out.println("The hasBluetooth : "+this.hasBluetooth);
        System.out.println("The numberOfHdmiPorts : "+this.numberOfHdmiPorts);
        System.out.println("The numberOfUsbPorts : "+this.numberOfUsbPorts);
        System.out.println("The operatingSystem : "+this.operatingSystem);
        System.out.println("The price : "+this.price);
        System.out.println("The warrantyYears : "+this.warrantyYears);
        System.out.println("The color : "+this.color);
        System.out.println("The soundSystem : "+this.soundSystem);
        System.out.println("The hasVoiceControl : "+this.hasVoiceControl);
        System.out.println("The manufacturerCountry : "+this.manufacturerCountry);
        System.out.println("The releaseYear : "+this.releaseYear);
        System.out.println("The energyRating : "+this.energyRating);
		channel.getChannelDetails();
    }
}