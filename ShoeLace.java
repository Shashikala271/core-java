class ShoeLace{

    String brand;
    String color;
    int length;
    String material;
    double price;
    boolean waterproof;
    String pattern;
    String type;
    String manufacturer;
    int stock;

    ShoeLace(){
        System.out.println("Default ShoeLace Constructor Invoked...");
    }
	
	ShoeLace(String brand, String color, int length, String material, double price,
             boolean waterproof, String pattern, String type, String manufacturer, int stock){

        System.out.println("Parameterized ShoeLace Constructor Invoked...");

        this.brand = brand;
        this.color = color;
        this.length = length;
        this.material = material;
        this.price = price;
        this.waterproof = waterproof;
        this.pattern = pattern;
        this.type = type;
        this.manufacturer = manufacturer;
        this.stock = stock;
    }

}