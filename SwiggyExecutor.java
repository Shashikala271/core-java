class SwiggyExecutor{
public static void main(String[] foods){
String food="Margherita";
double refer=Swiggy.search(food);
System.out.println("The cost of the "+food+" is: "+refer);
}


}