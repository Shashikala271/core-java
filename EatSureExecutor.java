class EatSureExecutor{
public static void main(String[] foods){
String food="Veg Club Sandwich";
double refer=EatSure.search(food);
System.out.println("The cost of the "+food+" is: "+refer);
food= "Cheese Corn Sandwich";
int quant=2;
double ref=EatSure.search(food,quant);
System.out.println("The cost of the "+food+" is: "+ref);
}


}