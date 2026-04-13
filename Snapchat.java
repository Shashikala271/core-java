class Snapchat{

SnapAccount account= new SnapAccount();
int snapId;



Snapchat(int snapId, SnapAccount account){
this.snapId=snapId;
this.account= account;
}





public void getDetails(){

System.out.println("The Account id is : "+this.account.accountId);
System.out.println("first name :"+this.account.firstName);
System.out.println("last name : "+this.account.lastName);
System.out.println("Gender : "+this.account.gender);
System.out.println("DOB: "+this.account.dob);
System.out.println("MObile number : "+this.account.mobileNumber);
System.out.println("Email : "+this.account.email);

}
}