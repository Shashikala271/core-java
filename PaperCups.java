class PaperCups{

    String brand;
    String material;
    String color;
    String size;
    String design;
    String usage;
    String country;

    int capacity;
    int price;
    int quantity;
    int packSize;
    int warranty;

    double weight;
    double rating;
    double discount;

    boolean isDisposable;
    boolean isEcoFriendly;
    boolean isDurable;
    boolean isLeakProof;
    boolean isAvailable;

    public PaperCups(){

        this("EcoCup","Paper","White","Medium","Plain","Tea","India",
             200,100,50,10,1,
             0.5,4.0,5.0,
             true,true,true,true,true);

        System.out.println("Default constructor invoked....");
    }

    public PaperCups(String brand,String material,String color,String size,String design,String usage,String country,
                     int capacity,int price,int quantity,int packSize,int warranty,
                     double weight,double rating,double discount,
                     boolean isDisposable,boolean isEcoFriendly,boolean isDurable,boolean isLeakProof,boolean isAvailable){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.material=material;
        this.color=color;
        this.size=size;
        this.design=design;
        this.usage=usage;
        this.country=country;

        this.capacity=capacity;
        this.price=price;
        this.quantity=quantity;
        this.packSize=packSize;
        this.warranty=warranty;

        this.weight=weight;
        this.rating=rating;
        this.discount=discount;

        this.isDisposable=isDisposable;
        this.isEcoFriendly=isEcoFriendly;
        this.isDurable=isDurable;
        this.isLeakProof=isLeakProof;
        this.isAvailable=isAvailable;
    }

    public void getPaperCupsDetails(){

        System.out.println("******** PaperCups Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Material: "+this.material);
        System.out.println("Color: "+this.color);
        System.out.println("Size: "+this.size);
        System.out.println("Design: "+this.design);
        System.out.println("Usage: "+this.usage);
        System.out.println("Country: "+this.country);

        System.out.println("Capacity: "+this.capacity);
        System.out.println("Price: "+this.price);
        System.out.println("Quantity: "+this.quantity);
        System.out.println("Pack Size: "+this.packSize);
        System.out.println("Warranty: "+this.warranty);

        System.out.println("Weight: "+this.weight);
        System.out.println("Rating: "+this.rating);
        System.out.println("Discount: "+this.discount);

        System.out.println("Disposable: "+this.isDisposable);
        System.out.println("EcoFriendly: "+this.isEcoFriendly);
        System.out.println("Durable: "+this.isDurable);
        System.out.println("LeakProof: "+this.isLeakProof);
        System.out.println("Available: "+this.isAvailable);
    }
}