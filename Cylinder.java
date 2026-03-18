class Cylinder{

    String brand;
    String type;
    String material;
    String color;
    String usage;
    String country;
    String gasType;

    int capacity;
    int price;
    int quantity;
    int expiryYear;
    int batchNo;

    double weight;
    double rating;
    double discount;

    boolean isRefillable;
    boolean isSafe;
    boolean isAvailable;
    boolean isPortable;
    boolean isCertified;

    public Cylinder(){

        this("HP","Gas","Steel","Red","Cooking","India","LPG",
             14,1000,1,2030,301,
             15.0,4.5,5.0,
             true,true,true,true,true);

        System.out.println("Default constructor invoked....");
    }

    public Cylinder(String brand,String type,String material,String color,String usage,String country,String gasType,
                    int capacity,int price,int quantity,int expiryYear,int batchNo,
                    double weight,double rating,double discount,
                    boolean isRefillable,boolean isSafe,boolean isAvailable,boolean isPortable,boolean isCertified){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.type=type;
        this.material=material;
        this.color=color;
        this.usage=usage;
        this.country=country;
        this.gasType=gasType;

        this.capacity=capacity;
        this.price=price;
        this.quantity=quantity;
        this.expiryYear=expiryYear;
        this.batchNo=batchNo;

        this.weight=weight;
        this.rating=rating;
        this.discount=discount;

        this.isRefillable=isRefillable;
        this.isSafe=isSafe;
        this.isAvailable=isAvailable;
        this.isPortable=isPortable;
        this.isCertified=isCertified;
    }

    public void getCylinderDetails(){

        System.out.println("******** Cylinder Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Type: "+this.type);
        System.out.println("Material: "+this.material);
        System.out.println("Color: "+this.color);
        System.out.println("Usage: "+this.usage);
        System.out.println("Country: "+this.country);
        System.out.println("Gas Type: "+this.gasType);

        System.out.println("Capacity: "+this.capacity);
        System.out.println("Price: "+this.price);
        System.out.println("Quantity: "+this.quantity);
        System.out.println("Expiry Year: "+this.expiryYear);
        System.out.println("Batch No: "+this.batchNo);

        System.out.println("Weight: "+this.weight);
        System.out.println("Rating: "+this.rating);
        System.out.println("Discount: "+this.discount);

        System.out.println("Refillable: "+this.isRefillable);
        System.out.println("Safe: "+this.isSafe);
        System.out.println("Available: "+this.isAvailable);
        System.out.println("Portable: "+this.isPortable);
        System.out.println("Certified: "+this.isCertified);
    }
}