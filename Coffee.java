class Coffee{

String brand;
int price;


Coffee(){

System.out.println("Default Coffee Costructor invoked.......");
}

Coffee(String brand, int price){

System.out.println("Parameterized constructor invoked...");
this.brand=brand;
this.price=price;
}

}