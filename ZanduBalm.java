class ZanduBalm {

    String brand;
    String type;
    String color;
    String manufacturer;
    String fragrance;
    String usage;
    String country;

    int weight;
    int price;
    int quantity;
    int expiryYear;
    int batchNo;

    double rating;
    double discount;
    double volume;

    boolean isAyurvedic;
    boolean isSafe;
    boolean isAvailable;
    boolean isOrganic;
    boolean isExported;
	

    public ZanduBalm(){

        this("Zandu","Pain Relief","Red","Emami","Herbal","Body","India",
             50,100,10,2026,101,
             4.5,10.0,25.0,
             true,true,true,true,false);

        System.out.println("Default constructor invoked....");
    }

    public ZanduBalm(String brand,String type,String color,String manufacturer,String fragrance,
                     String usage,String country,int weight,int price,int quantity,int expiryYear,int batchNo,
                     double rating,double discount,double volume,
                     boolean isAyurvedic,boolean isSafe,boolean isAvailable,boolean isOrganic,boolean isExported){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.type=type;
        this.color=color;
        this.manufacturer=manufacturer;
        this.fragrance=fragrance;
        this.usage=usage;
        this.country=country;
        this.weight=weight;
        this.price=price;
        this.quantity=quantity;
        this.expiryYear=expiryYear;
        this.batchNo=batchNo;
        this.rating=rating;
        this.discount=discount;
        this.volume=volume;
        this.isAyurvedic=isAyurvedic;
        this.isSafe=isSafe;
        this.isAvailable=isAvailable;
        this.isOrganic=isOrganic;
        this.isExported=isExported;
    }

    public void getZanduBalmDetails(){

        System.out.println("******** ZanduBalm Details ********");

        System.out.println("Brand: " + this.brand);
        System.out.println("Type: " + this.type);
        System.out.println("Color: " + this.color);
        System.out.println("Manufacturer: " + this.manufacturer);
        System.out.println("Fragrance: " + this.fragrance);
        System.out.println("Usage: " + this.usage);
        System.out.println("Country: " + this.country);

        System.out.println("Weight: " + this.weight);
        System.out.println("Price: " + this.price);
        System.out.println("Quantity: " + this.quantity);
        System.out.println("Expiry Year: " + this.expiryYear);
        System.out.println("Batch No: " + this.batchNo);

        System.out.println("Rating: " + this.rating);
        System.out.println("Discount: " + this.discount);
        System.out.println("Volume: " + this.volume);

        System.out.println("Is Ayurvedic: " + this.isAyurvedic);
        System.out.println("Is Safe: " + this.isSafe);
        System.out.println("Is Available: " + this.isAvailable);
        System.out.println("Is Organic: " + this.isOrganic);
        System.out.println("Is Exported: " + this.isExported);
    }
}