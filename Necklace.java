class Necklace{

    String brand;
    String material;
    String color;
    double price;
    int length;
    double weight;
    boolean gold;
    boolean silver;
    String design;
    String stoneType;
    int stoneCount;
    String manufacturer;
    String country;
    int warrantyYears;
    boolean adjustable;
    String shape;
    String occasion;
    String gender;
    String finish;
    int stock;

    Necklace(){
        System.out.println("Default Necklace Constructor invoked...");
    }

    Necklace(String brand,String material,String color,double price,int length,double weight,
             boolean gold,boolean silver,String design,String stoneType,int stoneCount,
             String manufacturer,String country,int warrantyYears,boolean adjustable,
             String shape,String occasion,String gender,String finish,int stock){

    System.out.println(" parameterized Necklace Constructor invoked...");
        this.brand=brand;
        this.material=material;
        this.color=color;
        this.price=price;
        this.length=length;
        this.weight=weight;
        this.gold=gold;
        this.silver=silver;
        this.design=design;
        this.stoneType=stoneType;
        this.stoneCount=stoneCount;
        this.manufacturer=manufacturer;
        this.country=country;
        this.warrantyYears=warrantyYears;
        this.adjustable=adjustable;
        this.shape=shape;
        this.occasion=occasion;
        this.gender=gender;
        this.finish=finish;
        this.stock=stock;
    }

}