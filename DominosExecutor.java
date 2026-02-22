class DominosExecutor{
public static void main(String[] foods){
String food="Classic Garlic Bread";
double refer=Dominos.search(food);
System.out.println("The cost of the "+food+" is: "+refer);
food="Paneer Red Sauce Pasta";
int quant=2;
double ref=Dominos.search(food,quant);
System.out.println("The cost of the "+food+" is: "+ref);
} 


}