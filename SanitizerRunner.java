class SanitizerRunner{

public static void main(String[] sani){

Sanitizer sanitizer=new Sanitizer();

sanitizer.brand="Detol";
sanitizer.quantityInML=50;
sanitizer.price=100.00;
sanitizer.isAlcoholBased=true;
sanitizer.fragrance="Tulsi";


System.out.println("The brand : "+sanitizer.brand);
System.out.println("The quantity In ML: "+sanitizer.quantityInML);
System.out.println("The price : "+sanitizer.price);
System.out.println("is Alcohol Based : "+sanitizer.isAlcoholBased);
System.out.println("The fragrance: "+sanitizer.fragrance);


}

}