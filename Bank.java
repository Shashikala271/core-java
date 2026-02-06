class Bank{

public static void main(String[] bank){

String bankName = "State Bank";
String branchManager = "Mr. Sandeep";
String branchLocation = "Hubli";

String accountTypes[] = {"Savings", "Current", "Fixed Deposit", "Recurring Deposit"};
String services[] = {"ATM", "Net Banking", "Loan", "Credit Card"};
String staffs[] = {"Raj", "Megha", "Arun", "Divya"};

System.out.println("The name of the bank: "+bankName);
System.out.println("The branch manager name: "+branchManager);
System.out.println("The branch location is: "+branchLocation);
System.out.println();
System.out.println("The no of account Types are: "+accountTypes.length);
for(String accountType: accountTypes) System.out.println(accountType);
System.out.println();
System.out.println("The no of services are: "+services.length);
for(String service: services)System.out.println(service);

System.out.println();
System.out.println("The no of staffs are: "+staffs.length);
for(String staff: staffs)System.out.println(staff);
}
}