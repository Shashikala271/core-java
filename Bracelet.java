class Bracelet{

    String brand;
    String material;
    String color;
    double price;
    int size;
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

    Bracelet(){
        System.out.println("Default Bracelet Constructor Invoked...");
    }
	
	 Bracelet(String brand,String material,String color,double price,int size,double weight,
             boolean gold,boolean silver,String design,String stoneType,int stoneCount,
             String manufacturer,String country,int warrantyYears,boolean adjustable,
             String shape,String occasion,String gender,String finish,int stock){

System.out.println(" parameterized  Constructor invoked...");
        this.brand=brand;
        this.material=material;
        this.color=color;
        this.price=price;
        this.size=size;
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