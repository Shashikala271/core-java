class ApplicationRunner{

public static void main(String[] appinfo){

ApplicationInfo app=new ApplicationInfo();
System.out.println("Started with Encapsulation.............");

app.setAppId(1);

System.out.println("The App Id is : "+app.getAppId());
System.out.println("--------------------------------");
app.setAppName("WhatsApp");
System.out.println("The App name is: "+app.getAppName());
System.out.println("--------------------------------");
app.setUpdatedOn("23-03-2006");
System.out.println("The App updated On: "+app.getUpdatedOn());
System.out.println("--------------------------------");
app.setReleasedOn("23-01-2002");
System.out.println("The App released on : "+app.getReleasedOn());

System.out.println("--------------------------------");

app.setDownloads("Downloaded");
System.out.println("The app is : "+app.getDownloads());

System.out.println("--------------------------------");

app.setAppPurchase("200$");
System.out.println("The App is Purchased At : "+app.getAppPurchase());

}

}