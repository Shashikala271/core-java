class BankAccountRunner{
public static void main(String[] bankinfo){
System.out.println("Main Started..........");
//BankAccount bank=new BankAccount();// only bankaccount sops
SavingAccount bank=new SavingAccount();//both bank account nd savingaccount sop are print

double avaliableBalance =bank.getBalance();
System.out.println("The current Balance is  : "+avaliableBalance);
bank.credit(200.00);
avaliableBalance =bank.getBalance();
System.out.println("The Avaliable balance is : "+avaliableBalance);
bank.debit(100.00);
avaliableBalance =bank.getBalance();
System.out.println("The avaliable Balance : "+avaliableBalance);

System.out.println("Main ended...");
}





}


//savingaccount bank= new bankaccount() === not possible 
//BankAccount bank=new SavingAccount();====polymorphism 
//Bill bill=new MobileBill=polymorphism == child = object, reference= parent