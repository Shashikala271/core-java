class Restuarant{

public static void main(String[] args){

String name="Udupi Restuarant";
String owner="Ram";
String address="Majestic";
String branches[]={"Majestic","JP nagar","Rajajinagar","Jayanagar"};
String mangers[]={"Raj","Arun","Naveen","Chethan"};
String menunames[]={"Strater","Chats"};

int sizebranches=branches.length;
int sizeManager=mangers.length;
System.out.println("The Restuarant informatio is :  ");
System.out.println("The name of the resturant is : "+name);
System.out.println("The owner name is: "+owner);
System.out.println("The address of the resturant is : "+address);
System.out.println("The number of Branches are : "+sizebranches);
for(String branch:branches) System.out.println(branch);

System.out.println("The number of mangers are: "+sizeManager);
for(String manger:mangers) System.out.println(manger);

}
}