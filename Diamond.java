class Diamond {

    int diamondId;
    String diamondName;
    double weightCarat;
    String color;
    String clarity;
    String cutType;
    String originCountry;
    int discoveryYear;
    double price;
    String shape;
    boolean isNatural;
    boolean isPolished;
    boolean isCertified;
    String certificationAgency;
    double hardness;
    String brillianceLevel;
    String ownerName;
    String historicalSignificance;
    int popularityRank;
    String status;

    public Diamond(int diamondId,String diamondName,double weightCarat,String color,
    String clarity,String cutType,String originCountry,int discoveryYear,double price,
    String shape,boolean isNatural,boolean isPolished,boolean isCertified,
    String certificationAgency,double hardness,String brillianceLevel,
    String ownerName,String historicalSignificance,int popularityRank,String status){

        this.diamondId=diamondId;
        this.diamondName=diamondName;
        this.weightCarat=weightCarat;
        this.color=color;
        this.clarity=clarity;
        this.cutType=cutType;
        this.originCountry=originCountry;
        this.discoveryYear=discoveryYear;
        this.price=price;
        this.shape=shape;
        this.isNatural=isNatural;
        this.isPolished=isPolished;
        this.isCertified=isCertified;
        this.certificationAgency=certificationAgency;
        this.hardness=hardness;
        this.brillianceLevel=brillianceLevel;
        this.ownerName=ownerName;
        this.historicalSignificance=historicalSignificance;
        this.popularityRank=popularityRank;
        this.status=status;
    }

    public void getDiamondDetails(){

        System.out.println("------");
        System.out.println("Diamond Details");
        System.out.println("diamondId : "+this.diamondId);
        System.out.println("diamondName : "+this.diamondName);
        System.out.println("weightCarat : "+this.weightCarat);
        System.out.println("color : "+this.color);
        System.out.println("clarity : "+this.clarity);
        System.out.println("cutType : "+this.cutType);
        System.out.println("originCountry : "+this.originCountry);
        System.out.println("discoveryYear : "+this.discoveryYear);
        System.out.println("price : "+this.price);
        System.out.println("shape : "+this.shape);
        System.out.println("isNatural : "+this.isNatural);
        System.out.println("isPolished : "+this.isPolished);
        System.out.println("isCertified : "+this.isCertified);
        System.out.println("certificationAgency : "+this.certificationAgency);
        System.out.println("hardness : "+this.hardness);
        System.out.println("brillianceLevel : "+this.brillianceLevel);
        System.out.println("ownerName : "+this.ownerName);
        System.out.println("historicalSignificance : "+this.historicalSignificance);
        System.out.println("popularityRank : "+this.popularityRank);
        System.out.println("status : "+this.status);
    }
}