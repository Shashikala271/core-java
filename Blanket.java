class Blanket{

    String brand;
    String color;
    String material;
    double price;
    int length;
    int width;

    Blanket(){
        System.out.println("Default Blanket Constructor Invoked...");
    }

    Blanket(String brand, String color, String material, double price, int length, int width){
        System.out.println("Parameterized Blanket Constructor Invoked...");
        this.brand = brand;
        this.color = color;
        this.material = material;
        this.price = price;
        this.length = length;
        this.width = width;
    }

}