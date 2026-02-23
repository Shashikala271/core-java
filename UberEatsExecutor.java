class UberEatsExecutor{
public static void main(String[] foods){
String food="Mushroom Noodles";
double refer=UberEats.search(food);
System.out.println("The cost of the "+food+" is: "+refer);
food="Blueberry Cake";
int quant=2;
double ref=UberEats.search(food,quant);
System.out.println("The cost of the "+food+" is: "+ref);
}
}