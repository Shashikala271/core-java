class Ecommerce {
public static void main(String[] ecom){

String storeName = "ShopEasy";
String founder = "Ravi";
String location = "Bangalore";

String branches[] = {"Bangalore", "Mumbai", "Delhi", "Hyderabad"};
String managers[] = {"Anita", "Suresh", "Kiran", "Megha"};
String categories[] = {"Electronics", "Clothing", "Home Appliances", "Books"};

System.out.println("The ecommerec name is : "+storeName);
System.out.println("The founder is : "+founder);
System.out.println("The location is : "+location);
System.out.println();
System.out.println("The number of branches are: "+branches.length);
for(String branch: branches) System.out.println(branch);
System.out.println();
System.out.println("The number of managers are: "+managers.length);
for(String manager:managers) System.out.println(manager);
System.out.println();
System.out.println("The number of categories are: "+categories.length);
for(String category: categories) System.out.println(category);


}
}