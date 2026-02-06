class PostOffice{
public static void main(String[] post){

String postOfficeName = "City Post Office";
String postMaster = "Kumar";
String location = "Bangalore";

String branches[] = {"Majestic", "Jayanagar", "Rajajinagar", "Indiranagar"};
String staffNames[] = {"Suresh", "Anita", "Mahesh", "Lakshmi"};
String services[] = {"Speed Post", "Registered Post", "Money Order", "Savings Account"};

System.out.println("The name of the post office: "+postOfficeName);
System.out.println("The post master name: "+postMaster);
System.out.println("The loaction of the post office: "+location);
System.out.println();

System.out.println("The number of branches are: "+branches.length);
for(String branch: branches) System.out.println(branch);
System.out.println();
System.out.println("The number of the staffs: "+staffNames.length);
for(String staffName: staffNames) System.out.println(staffName);
System.out.println();
System.out.println("The number of services available are: "+services.length);
for(String service: services) System.out.println(service);


}
}