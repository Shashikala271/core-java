class Racket{

    String brand;
    String sportType;
    double price;
    String color;
    int weight;
    String material;
    int length;
    boolean professional;
    String gripType;
    int stringCount;

    // Default Constructor
    Racket(){
        System.out.println("Default Racket Constructor Invoked");
    }

    // Parameterized Constructor
    Racket(String brand,String sportType,double price,String color,int weight,String material,int length,boolean professional,String gripType,int stringCount){

        System.out.println("Parameterized Racket Constructor Invoked");

        this.brand=brand;
        this.sportType=sportType;
        this.price=price;
        this.color=color;
        this.weight=weight;
        this.material=material;
        this.length=length;
        this.professional=professional;
        this.gripType=gripType;
        this.stringCount=stringCount;
    }
}