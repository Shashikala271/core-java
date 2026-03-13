class Helmet {

    String brand;
    String color;
    double price;

    Helmet(){
        System.out.println("Default Helmet Constructor Invoked...");
    }
	
	Helmet(String brand, String color, double price){
        System.out.println("Parameterized Helmet Constructor Invoked...");
        this.brand = brand;
        this.color = color;
        this.price = price;
    }

}