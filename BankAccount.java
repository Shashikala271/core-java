class BankAccount extends Object{

private double balance;


public BankAccount(){
	super();
	System.out.println("bank account just created...");
}

public double getBalance(){
return balance;
}
public void credit(double amount){
System.out.println("The credit started..");
if(amount>0){
balance=balance+amount;

}else{
System.out.println("Please provide the valid amount..");
}

}
public void debit(double amount){
System.out.println("The debit started");
if(amount<=balance){
balance=balance-amount;
}else{
System.out.println("Insufficient balance...");
}

}


}