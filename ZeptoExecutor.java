class ZeptoExecutor{
public static void main(String[] foods){
String food="Chole Chawal";
int quant=2;
double refer=Zepto.search(food);
System.out.println("The cost of the "+food+" is: "+refer);
food="Chole Chawal";
double ref=Zepto.search(food,quant);
System.out.println("The cost of the "+food+" is: "+ref);
}
}