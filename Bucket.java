class Bucket{
    String brand;
    String color;
    int capacity;
    double price;
    boolean plastic;
	
Bucket(){
System.out.println("Default Bucket Constructor invoked...");

}
Bucket(String brand,String color,int capacity,double price,boolean plastic){
System.out.println("Parameterized Bucket Constructor invoked...");
this.brand=brand;
this.color=color;
this.capacity=capacity;
this.price=price;
this.plastic=plastic;
}

}