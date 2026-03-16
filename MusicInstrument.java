class MusicInstrument {

    int instrumentId;
    String instrumentName;
    String instrumentType;
    String brandName;
    String material;
    double price;
    double weight;
    String color;
    String originCountry;
    int manufacturingYear;
    boolean isElectric;
    boolean isAcoustic;
    boolean hasAmplifier;
    String soundRange;
    String tuningType;
    int warrantyYears;
    String usageType;
    String maintenanceLevel;
    int popularityRank;
    String status;

    public MusicInstrument(int instrumentId,String instrumentName,String instrumentType,
    String brandName,String material,double price,double weight,String color,
    String originCountry,int manufacturingYear,boolean isElectric,boolean isAcoustic,
    boolean hasAmplifier,String soundRange,String tuningType,int warrantyYears,
    String usageType,String maintenanceLevel,int popularityRank,String status){

        this.instrumentId=instrumentId;
        this.instrumentName=instrumentName;
        this.instrumentType=instrumentType;
        this.brandName=brandName;
        this.material=material;
        this.price=price;
        this.weight=weight;
        this.color=color;
        this.originCountry=originCountry;
        this.manufacturingYear=manufacturingYear;
        this.isElectric=isElectric;
        this.isAcoustic=isAcoustic;
        this.hasAmplifier=hasAmplifier;
        this.soundRange=soundRange;
        this.tuningType=tuningType;
        this.warrantyYears=warrantyYears;
        this.usageType=usageType;
        this.maintenanceLevel=maintenanceLevel;
        this.popularityRank=popularityRank;
        this.status=status;
    }

    public void getInstrumentDetails(){

        System.out.println("------");
        System.out.println("Music Instrument Details");
        System.out.println("instrumentId : "+this.instrumentId);
        System.out.println("instrumentName : "+this.instrumentName);
        System.out.println("instrumentType : "+this.instrumentType);
        System.out.println("brandName : "+this.brandName);
        System.out.println("material : "+this.material);
        System.out.println("price : "+this.price);
        System.out.println("weight : "+this.weight);
        System.out.println("color : "+this.color);
        System.out.println("originCountry : "+this.originCountry);
        System.out.println("manufacturingYear : "+this.manufacturingYear);
        System.out.println("isElectric : "+this.isElectric);
        System.out.println("isAcoustic : "+this.isAcoustic);
        System.out.println("hasAmplifier : "+this.hasAmplifier);
        System.out.println("soundRange : "+this.soundRange);
        System.out.println("tuningType : "+this.tuningType);
        System.out.println("warrantyYears : "+this.warrantyYears);
        System.out.println("usageType : "+this.usageType);
        System.out.println("maintenanceLevel : "+this.maintenanceLevel);
        System.out.println("popularityRank : "+this.popularityRank);
        System.out.println("status : "+this.status);
    }
}