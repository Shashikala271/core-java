class SoapHolder{

    String brand;
    String material;
    String color;
    String shape;
    String design;
    String usage;
    String country;

    int length;
    int width;
    int price;
    int quantity;
    int warranty;

    double weight;
    double rating;
    double discount;

    boolean isWaterproof;
    boolean isDurable;
    boolean isEcoFriendly;
    boolean isPortable;
    boolean isAvailable;

    public SoapHolder(){

        this("HomeStore","Plastic","White","Rectangle","Simple","Bathroom","India",
             10,5,150,2,1,
             0.3,4.2,5.0,
             true,true,true,true,true);

        System.out.println("Default constructor invoked....");
    }

    public SoapHolder(String brand,String material,String color,String shape,String design,String usage,String country,
                      int length,int width,int price,int quantity,int warranty,
                      double weight,double rating,double discount,
                      boolean isWaterproof,boolean isDurable,boolean isEcoFriendly,boolean isPortable,boolean isAvailable){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.material=material;
        this.color=color;
        this.shape=shape;
        this.design=design;
        this.usage=usage;
        this.country=country;

        this.length=length;
        this.width=width;
        this.price=price;
        this.quantity=quantity;
        this.warranty=warranty;

        this.weight=weight;
        this.rating=rating;
        this.discount=discount;

        this.isWaterproof=isWaterproof;
        this.isDurable=isDurable;
        this.isEcoFriendly=isEcoFriendly;
        this.isPortable=isPortable;
        this.isAvailable=isAvailable;
    }

    public void getSoapHolderDetails(){

        System.out.println("******** SoapHolder Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Material: "+this.material);
        System.out.println("Color: "+this.color);
        System.out.println("Shape: "+this.shape);
        System.out.println("Design: "+this.design);
        System.out.println("Usage: "+this.usage);
        System.out.println("Country: "+this.country);

        System.out.println("Length: "+this.length);
        System.out.println("Width: "+this.width);
        System.out.println("Price: "+this.price);
        System.out.println("Quantity: "+this.quantity);
        System.out.println("Warranty: "+this.warranty);

        System.out.println("Weight: "+this.weight);
        System.out.println("Rating: "+this.rating);
        System.out.println("Discount: "+this.discount);

        System.out.println("Waterproof: "+this.isWaterproof);
        System.out.println("Durable: "+this.isDurable);
        System.out.println("EcoFriendly: "+this.isEcoFriendly);
        System.out.println("Portable: "+this.isPortable);
        System.out.println("Available: "+this.isAvailable);
    }
}