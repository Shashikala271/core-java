class ZomatoExecutor{
public static void main(String[] foodN){
String food="pizza";
int quant=2;
double refer=Zomato.search(food);
double ref=Zomato.search(food,quant);
System.out.println("The cost of the "+food+"is: "+refer);
System.out.println("The cost of the "+food+"is: "+ref);
}


}