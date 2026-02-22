class BlinkItExecutor{
public static void main(String[] foods){
String food="Paneer Momos";
int quant=2;
double refer=BlinkIt.search(food);
System.out.println("The cost of the "+food+" is: "+refer);
food="Veg Spring Rolls";
double ref=BlinkIt.search(food,quant);
System.out.println("The cost of the "+food+" is: "+ref);
}
}