class LionDates{

    String brand;
    String type;
    String color;
    String taste;
    String usage;
    String country;
    String packaging;

    int weight;
    int price;
    int quantity;
    int expiryYear;
    int batchNo;

    double rating;
    double discount;
    double sugarLevel;

    boolean isFresh;
    boolean isOrganic;
    boolean isAvailable;
    boolean isHealthy;
    boolean isPacked;

    public LionDates(){

        this("Lion","Dry Fruit","Brown","Sweet","Eating","UAE","Box",
             500,300,2,2026,201,
             4.6,5.0,70.0,
             true,true,true,true,true);

        System.out.println("Default constructor invoked....");
    }

    public LionDates(String brand,String type,String color,String taste,String usage,String country,String packaging,
                     int weight,int price,int quantity,int expiryYear,int batchNo,
                     double rating,double discount,double sugarLevel,
                     boolean isFresh,boolean isOrganic,boolean isAvailable,boolean isHealthy,boolean isPacked){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.type=type;
        this.color=color;
        this.taste=taste;
        this.usage=usage;
        this.country=country;
        this.packaging=packaging;

        this.weight=weight;
        this.price=price;
        this.quantity=quantity;
        this.expiryYear=expiryYear;
        this.batchNo=batchNo;

        this.rating=rating;
        this.discount=discount;
        this.sugarLevel=sugarLevel;

        this.isFresh=isFresh;
        this.isOrganic=isOrganic;
        this.isAvailable=isAvailable;
        this.isHealthy=isHealthy;
        this.isPacked=isPacked;
    }

    public void getLionDatesDetails(){

        System.out.println("******** LionDates Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Type: "+this.type);
        System.out.println("Color: "+this.color);
        System.out.println("Taste: "+this.taste);
        System.out.println("Usage: "+this.usage);
        System.out.println("Country: "+this.country);
        System.out.println("Packaging: "+this.packaging);

        System.out.println("Weight: "+this.weight);
        System.out.println("Price: "+this.price);
        System.out.println("Quantity: "+this.quantity);
        System.out.println("Expiry Year: "+this.expiryYear);
        System.out.println("Batch No: "+this.batchNo);

        System.out.println("Rating: "+this.rating);
        System.out.println("Discount: "+this.discount);
        System.out.println("Sugar Level: "+this.sugarLevel);

        System.out.println("Fresh: "+this.isFresh);
        System.out.println("Organic: "+this.isOrganic);
        System.out.println("Available: "+this.isAvailable);
        System.out.println("Healthy: "+this.isHealthy);
        System.out.println("Packed: "+this.isPacked);
    }
}