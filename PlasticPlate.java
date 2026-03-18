class PlasticPlate{

    String brand;
    String material;
    String color;
    String shape;
    String design;
    String usage;
    String country;

    int diameter;
    int price;
    int quantity;
    int packSize;
    int warranty;

    double weight;
    double rating;
    double discount;

    boolean isDisposable;
    boolean isReusable;
    boolean isEcoFriendly;
    boolean isDurable;
    boolean isAvailable;

    public PlasticPlate(){

        this("ServeWell","Plastic","White","Round","Plain","Dining","India",
             25,200,10,5,1,
             0.5,4.2,5.0,
             true,true,false,true,true);

        System.out.println("Default constructor invoked....");
    }

    public PlasticPlate(String brand,String material,String color,String shape,String design,String usage,String country,
                        int diameter,int price,int quantity,int packSize,int warranty,
                        double weight,double rating,double discount,
                        boolean isDisposable,boolean isReusable,boolean isEcoFriendly,boolean isDurable,boolean isAvailable){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.material=material;
        this.color=color;
        this.shape=shape;
        this.design=design;
        this.usage=usage;
        this.country=country;

        this.diameter=diameter;
        this.price=price;
        this.quantity=quantity;
        this.packSize=packSize;
        this.warranty=warranty;

        this.weight=weight;
        this.rating=rating;
        this.discount=discount;

        this.isDisposable=isDisposable;
        this.isReusable=isReusable;
        this.isEcoFriendly=isEcoFriendly;
        this.isDurable=isDurable;
        this.isAvailable=isAvailable;
    }

    public void getPlasticPlateDetails(){

        System.out.println("******** PlasticPlate Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Material: "+this.material);
        System.out.println("Color: "+this.color);
        System.out.println("Shape: "+this.shape);
        System.out.println("Design: "+this.design);
        System.out.println("Usage: "+this.usage);
        System.out.println("Country: "+this.country);

        System.out.println("Diameter: "+this.diameter);
        System.out.println("Price: "+this.price);
        System.out.println("Quantity: "+this.quantity);
        System.out.println("Pack Size: "+this.packSize);
        System.out.println("Warranty: "+this.warranty);

        System.out.println("Weight: "+this.weight);
        System.out.println("Rating: "+this.rating);
        System.out.println("Discount: "+this.discount);

        System.out.println("Disposable: "+this.isDisposable);
        System.out.println("Reusable: "+this.isReusable);
        System.out.println("EcoFriendly: "+this.isEcoFriendly);
        System.out.println("Durable: "+this.isDurable);
        System.out.println("Available: "+this.isAvailable);
    }
}