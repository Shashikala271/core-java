class TediBarLotion {

    String brand;
    String type;
    String color;
    String fragrance;
    String usage;
    String country;
    String skinType;

    int volume;
    int price;
    int quantity;
    int expiryYear;
    int batchNo;

    double rating;
    double discount;
    double phLevel;

    boolean isOrganic;
    boolean isDermatologyTested;
    boolean isAvailable;
    boolean isSafe;
    boolean isExported;

    public TediBarLotion(){

        this("Tedibar","Baby Lotion","White","Mild","Skin Care","India","Sensitive",
             100,250,5,2027,201,
             4.6,8.0,5.5,
             true,true,true,true,false);

        System.out.println("Default constructor invoked....");
    }

    public TediBarLotion(String brand,String type,String color,String fragrance,String usage,String country,String skinType,
                         int volume,int price,int quantity,int expiryYear,int batchNo,
                         double rating,double discount,double phLevel,
                         boolean isOrganic,boolean isDermatologyTested,boolean isAvailable,boolean isSafe,boolean isExported){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.type=type;
        this.color=color;
        this.fragrance=fragrance;
        this.usage=usage;
        this.country=country;
        this.skinType=skinType;
        this.volume=volume;
        this.price=price;
        this.quantity=quantity;
        this.expiryYear=expiryYear;
        this.batchNo=batchNo;
        this.rating=rating;
        this.discount=discount;
        this.phLevel=phLevel;
        this.isOrganic=isOrganic;
        this.isDermatologyTested=isDermatologyTested;
        this.isAvailable=isAvailable;
        this.isSafe=isSafe;
        this.isExported=isExported;
    }

    public void getTediBarLotionDetails(){

        System.out.println("******** TediBarLotion Details ********");

        System.out.println("Brand: " + this.brand);
        System.out.println("Type: " + this.type);
        System.out.println("Color: " + this.color);
        System.out.println("Fragrance: " + this.fragrance);
        System.out.println("Usage: " + this.usage);
        System.out.println("Country: " + this.country);
        System.out.println("Skin Type: " + this.skinType);

        System.out.println("Volume: " + this.volume);
        System.out.println("Price: " + this.price);
        System.out.println("Quantity: " + this.quantity);
        System.out.println("Expiry Year: " + this.expiryYear);
        System.out.println("Batch No: " + this.batchNo);

        System.out.println("Rating: " + this.rating);
        System.out.println("Discount: " + this.discount);
        System.out.println("pH Level: " + this.phLevel);

        System.out.println("Is Organic: " + this.isOrganic);
        System.out.println("Is Dermatology Tested: " + this.isDermatologyTested);
        System.out.println("Is Available: " + this.isAvailable);
        System.out.println("Is Safe: " + this.isSafe);
        System.out.println("Is Exported: " + this.isExported);
    }
}