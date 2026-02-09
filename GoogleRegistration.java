class   GoogleRegistration   {
public static void main(String[] google){

/*String firstName ="Ram";
String lastName="Raj";
String userNameOrEmail ="ramraja@gmail.com";
String password="dkjhdhkj";
String confirmPassword="dkjhdhkj";
long phoneNumber=9142343687L;
String dateOfBirth="23-02-2000";
String gender="Male";

System.out.println("First Name: "+firstName);
System.out.println("Last name : "+lastName);
System.out.println("UserName or email :"+ userNameOrEmail);
System.out.println("Password : "+ password);
System.out.println("Confirm Password : "+confirmPassword);
System.out.println("Phone Number : "+ phoneNumber);
System.out.println("Date of birth :"+dateOfBirth);
System.out.println("Gender : "+gender);*/

saveUser("Ram","Raj","ramraja@gmail","ijeiej23","ijeiej23",9883728291L,"23-02-2000","Male");
}

static void saveUser(String firstName,String lastName,String userNameOrEmail,String password,String confirmPassword,
long phoneNumber,String dateOfBirth,String gender){
System.out.println("First Name: "+firstName);
System.out.println("Last name : "+lastName);
System.out.println("UserName or email :"+ userNameOrEmail);
System.out.println("Password : "+ password);
System.out.println("Confirm Password : "+confirmPassword);
System.out.println("Phone Number : "+ phoneNumber);
System.out.println("Date of birth :"+dateOfBirth);
System.out.println("Gender : "+gender);
	
}
}