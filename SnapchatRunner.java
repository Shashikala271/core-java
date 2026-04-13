class SnapchatRunner{

public static void main(String [] snapinfo){


SnapAccount account = new SnapAccount();

Snapchat snap= new Snapchat(1,account);

System.out.println(snap.snapId);
account.accountId=2;
account.firstName="Ram";
account.lastName="das";
account.gender="Male";
account.dob="30-02-2000";
account.mobileNumber=9863454576L;
account.email="ram@gmail.com";

snap.getDetails();

}




}