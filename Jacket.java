class Jacket{
    String brand;
    String color;
    int size;
    double price;
    boolean waterproof;
	
	Jacket(){
	System.out.println("Default Jacket Constructor invoked..");
	
	}
	
	Jacket(String brand,String color,int size,double price,boolean waterproof){
	 
	 System.out.println("Parameterized Jacket Constructor invoked..");
	 
	 this.brand=brand;
	 this.color=color;
	 this.size=size;
	 this.price=price;
	 this.waterproof=waterproof;
	
	}
	
}