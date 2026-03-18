class TheoBroma{

    String brand;
    String type;
    String flavor;
    String category;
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
    double sweetness;

    boolean isFresh;
    boolean isEggless;
    boolean isAvailable;
    boolean isPopular;
    boolean isPacked;

    public TheoBroma(){

        this("TheoBroma","Cake","Chocolate","Bakery","Eating","India","Box",
             1000,800,1,2025,501,
             4.8,10.0,80.0,
             true,false,true,true,true);

        System.out.println("Default constructor invoked....");
    }

    public TheoBroma(String brand,String type,String flavor,String category,String usage,String country,String packaging,
                     int weight,int price,int quantity,int expiryYear,int batchNo,
                     double rating,double discount,double sweetness,
                     boolean isFresh,boolean isEggless,boolean isAvailable,boolean isPopular,boolean isPacked){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.type=type;
        this.flavor=flavor;
        this.category=category;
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
        this.sweetness=sweetness;

        this.isFresh=isFresh;
        this.isEggless=isEggless;
        this.isAvailable=isAvailable;
        this.isPopular=isPopular;
        this.isPacked=isPacked;
    }

    public void getTheoBromaDetails(){

        System.out.println("******** TheoBroma Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Type: "+this.type);
        System.out.println("Flavor: "+this.flavor);
        System.out.println("Category: "+this.category);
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
        System.out.println("Sweetness: "+this.sweetness);

        System.out.println("Fresh: "+this.isFresh);
        System.out.println("Eggless: "+this.isEggless);
        System.out.println("Available: "+this.isAvailable);
        System.out.println("Popular: "+this.isPopular);
        System.out.println("Packed: "+this.isPacked);
    }
}