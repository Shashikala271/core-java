class SwiggyExecutor{
public static void main(String[] foods){
String food="Margherita";
double refer=Swiggy.search(food);
System.out.println("The cost of the "+food+" is: "+refer);
food="Capsicum Pizza";
int quant=2;
double ref=Swiggy.search(food,quant);
System.out.println("The cost of the "+food+" is: "+ref);


}
}