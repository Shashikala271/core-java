class BedSheet{

    String brand;
    String material;
    String color;
    String size;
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

    boolean isWashable;
    boolean isDurable;
    boolean isEcoFriendly;
    boolean isSoft;
    boolean isAvailable;

    public BedSheet(){

        this("HomeStyle","Cotton","Blue","King","Floral","Bedroom","India",
             200,180,1200,2,1,
             1.2,4.3,10.0,
             true,true,true,true,true);

        System.out.println("Default constructor invoked....");
    }

    public BedSheet(String brand,String material,String color,String size,String design,String usage,String country,
                    int length,int width,int price,int quantity,int warranty,
                    double weight,double rating,double discount,
                    boolean isWashable,boolean isDurable,boolean isEcoFriendly,boolean isSoft,boolean isAvailable){

        System.out.println("Parameterized constructor invoked...");

        this.brand=brand;
        this.material=material;
        this.color=color;
        this.size=size;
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

        this.isWashable=isWashable;
        this.isDurable=isDurable;
        this.isEcoFriendly=isEcoFriendly;
        this.isSoft=isSoft;
        this.isAvailable=isAvailable;
    }

    public void getBedSheetDetails(){

        System.out.println("******** BedSheet Details ********");

        System.out.println("Brand: "+this.brand);
        System.out.println("Material: "+this.material);
        System.out.println("Color: "+this.color);
        System.out.println("Size: "+this.size);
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

        System.out.println("Washable: "+this.isWashable);
        System.out.println("Durable: "+this.isDurable);
        System.out.println("EcoFriendly: "+this.isEcoFriendly);
        System.out.println("Soft: "+this.isSoft);
        System.out.println("Available: "+this.isAvailable);
    }
}