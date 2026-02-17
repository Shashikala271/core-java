class CellPhoneExecutor{
public static void main(String[] cell){
String contactName="ram";
long ref=CellPhone.getContactNumber(contactName);
System.out.println("The Contact Number is: "+ref);
long refer=CellPhone.getContactNumber(contactName);
System.out.println("The Contact Number is: "+refer);


}
}