class BarRunner{
public static void main(String[] bardetails){

Bar bar =new Bar();
bar.barName="Horizon";
bar.ownerName="Ram";
bar.licenseNumber="23SDI98";
bar.hasDanceFloor=true;
bar.capacity=50;


System.out.println("The Bar name is: "+bar.barName);
System.out.println("The ownerName is : "+bar.ownerName);
System.out.println("The licenseNumber of bar is: "+bar.licenseNumber);
System.out.println("The bar hasDanceFloor :"+bar.hasDanceFloor);
System.out.println("The capacity of bar: "+bar.capacity);


}


}