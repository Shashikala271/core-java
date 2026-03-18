class Sunscream{

    String brand;
    String type;
    String color;
    String usage;
    String country;
    String skinType;
    String spfCategory;

    int volume;
    int price;
    int quantity;
    int expiryYear;
    int batchNo;

    double rating;
    double discount;
    double spfValue;

    boolean isWaterResistant;
    boolean isDermatologyTested;
    boolean isAvailable;
    boolean isSafe;
    boolean isOrganic;

    public Sunscream(){

        this("Nivea","Cream","White","Skin Care","India","All","SPF50",
             100,350,2,2027,101,
             4.5,10.0,50.0,
             true,true,true,true,false);

        System.out.println("Default constructor invoked....");
    }

    public Sunscream(String brand,String type,String color,String usage,String country,String skinType,String spfCategory,
                     int volume,int price,int quantity,int expiryYear,int batchNo,
                     double rating,double discount,double spfValue,
                     boolean isWaterResistant,boolean isDermatologyTested,boolean isAvailable,boolean isSafe,boolean isOrganic){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.type=type;
        this.color=color;
        this.usage=usage;
        this.country=country;
        this.skinType=skinType;
        this.spfCategory=spfCategory;

        this.volume=volume;
        this.price=price;
        this.quantity=quantity;
        this.expiryYear=expiryYear;
        this.batchNo=batchNo;

        this.rating=rating;
        this.discount=discount;
        this.spfValue=spfValue;

        this.isWaterResistant=isWaterResistant;
        this.isDermatologyTested=isDermatologyTested;
        this.isAvailable=isAvailable;
        this.isSafe=isSafe;
        this.isOrganic=isOrganic;
    }

    public void getSunscreamDetails(){

        System.out.println("******** Sunscream Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Type: "+this.type);
        System.out.println("Color: "+this.color);
        System.out.println("Usage: "+this.usage);
        System.out.println("Country: "+this.country);
        System.out.println("Skin Type: "+this.skinType);
        System.out.println("SPF Category: "+this.spfCategory);

        System.out.println("Volume: "+this.volume);
        System.out.println("Price: "+this.price);
        System.out.println("Quantity: "+this.quantity);
        System.out.println("Expiry Year: "+this.expiryYear);
        System.out.println("Batch No: "+this.batchNo);

        System.out.println("Rating: "+this.rating);
        System.out.println("Discount: "+this.discount);
        System.out.println("SPF Value: "+this.spfValue);

        System.out.println("Water Resistant: "+this.isWaterResistant);
        System.out.println("Dermatology Tested: "+this.isDermatologyTested);
        System.out.println("Available: "+this.isAvailable);
        System.out.println("Safe: "+this.isSafe);
        System.out.println("Organic: "+this.isOrganic);
    }
}