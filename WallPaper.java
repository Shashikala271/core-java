class WallPaper {

String brand;
String color;
String pattern;
String material;
double price;
double width;
double height;
boolean washable;
String design;
int stock;

WallPaper(String brand,String color,String pattern,String material,double price,double width,double height,boolean washable,String design,int stock){

this.brand = brand;
this.color = color;
this.pattern = pattern;
this.material = material;
this.price = price;
this.width = width;
this.height = height;
this.washable = washable;
this.design = design;
this.stock = stock;

}

void display(){

System.out.println("brand: "+this.brand);
System.out.println("color: "+this.color);
System.out.println("pattern: "+this.pattern);
System.out.println("material: "+this.material);
System.out.println("price"+this.price);
System.out.println("width: "+this.width);
System.out.println("height: "+this.height);
System.out.println("washable: "+this.washable);
System.out.println("design: "+this.design);
System.out.println("stock: "+this.stock);

}

}