class BankRunner {

    public static void main(String[] bankinfo) {

        System.out.println("Started with Encapsulation.............");

        Bank b1 = new Bank();
        b1.setBankId(1);
        b1.setBankName("SBI");
        b1.setBranchName("Branch1");
        b1.setIfscCode("IFSC001");
        b1.setAccountHolderName("User1");
        b1.setBalance(1000);
        b1.setActive(true);

        System.out.println("Id: " + b1.getBankId());
        System.out.println("Bank: " + b1.getBankName());
        System.out.println("Branch: " + b1.getBranchName());
        System.out.println("IFSC: " + b1.getIfscCode());
        System.out.println("Holder: " + b1.getAccountHolderName());
        System.out.println("Balance: " + b1.getBalance());
        System.out.println("Active: " + b1.isActive());
        System.out.println("--------------------------------");

        Bank b2 = new Bank();
        b2.setBankId(2);
        b2.setBankName("HDFC");
        b2.setBranchName("Branch2");
        b2.setIfscCode("IFSC002");
        b2.setAccountHolderName("User2");
        b2.setBalance(2000);
        b2.setActive(false);

        System.out.println("Id: " + b2.getBankId());
        System.out.println("Bank: " + b2.getBankName());
        System.out.println("Branch: " + b2.getBranchName());
        System.out.println("IFSC: " + b2.getIfscCode());
        System.out.println("Holder: " + b2.getAccountHolderName());
        System.out.println("Balance: " + b2.getBalance());
        System.out.println("Active: " + b2.isActive());
        System.out.println("--------------------------------");

        Bank b3 = new Bank();
        b3.setBankId(3);
        b3.setBankName("ICICI");
        b3.setBranchName("Branch3");
        b3.setIfscCode("IFSC003");
        b3.setAccountHolderName("User3");
        b3.setBalance(3000);
        b3.setActive(true);

        System.out.println("Id: " + b3.getBankId());
        System.out.println("Bank: " + b3.getBankName());
        System.out.println("Branch: " + b3.getBranchName());
        System.out.println("IFSC: " + b3.getIfscCode());
        System.out.println("Holder: " + b3.getAccountHolderName());
        System.out.println("Balance: " + b3.getBalance());
        System.out.println("Active: " + b3.isActive());
        System.out.println("--------------------------------");

        Bank b4 = new Bank();
        b4.setBankId(4);
        b4.setBankName("Axis");
        b4.setBranchName("Branch4");
        b4.setIfscCode("IFSC004");
        b4.setAccountHolderName("User4");
        b4.setBalance(4000);
        b4.setActive(false);

        System.out.println("Id: " + b4.getBankId());
        System.out.println("Bank: " + b4.getBankName());
        System.out.println("Branch: " + b4.getBranchName());
        System.out.println("IFSC: " + b4.getIfscCode());
        System.out.println("Holder: " + b4.getAccountHolderName());
        System.out.println("Balance: " + b4.getBalance());
        System.out.println("Active: " + b4.isActive());
        System.out.println("--------------------------------");

        Bank b5 = new Bank();
        b5.setBankId(5);
        b5.setBankName("Canara");
        b5.setBranchName("Branch5");
        b5.setIfscCode("IFSC005");
        b5.setAccountHolderName("User5");
        b5.setBalance(5000);
        b5.setActive(true);

        System.out.println("Id: " + b5.getBankId());
        System.out.println("Bank: " + b5.getBankName());
        System.out.println("Branch: " + b5.getBranchName());
        System.out.println("IFSC: " + b5.getIfscCode());
        System.out.println("Holder: " + b5.getAccountHolderName());
        System.out.println("Balance: " + b5.getBalance());
        System.out.println("Active: " + b5.isActive());
        System.out.println("--------------------------------");
		
		
		Bank b6 = new Bank();
b6.setBankId(6);
b6.setBankName("SBI");
b6.setBranchName("Branch6");
b6.setIfscCode("IFSC006");
b6.setAccountHolderName("User6");
b6.setBalance(6000);
b6.setActive(false);

System.out.println("Id: " + b6.getBankId());
System.out.println("Bank: " + b6.getBankName());
System.out.println("Branch: " + b6.getBranchName());
System.out.println("IFSC: " + b6.getIfscCode());
System.out.println("Holder: " + b6.getAccountHolderName());
System.out.println("Balance: " + b6.getBalance());
System.out.println("Active: " + b6.isActive());
System.out.println("--------------------------------");

Bank b7 = new Bank();
b7.setBankId(7);
b7.setBankName("HDFC");
b7.setBranchName("Branch7");
b7.setIfscCode("IFSC007");
b7.setAccountHolderName("User7");
b7.setBalance(7000);
b7.setActive(true);

System.out.println("Id: " + b7.getBankId());
System.out.println("Bank: " + b7.getBankName());
System.out.println("Branch: " + b7.getBranchName());
System.out.println("IFSC: " + b7.getIfscCode());
System.out.println("Holder: " + b7.getAccountHolderName());
System.out.println("Balance: " + b7.getBalance());
System.out.println("Active: " + b7.isActive());
System.out.println("--------------------------------");

Bank b8 = new Bank();
b8.setBankId(8);
b8.setBankName("ICICI");
b8.setBranchName("Branch8");
b8.setIfscCode("IFSC008");
b8.setAccountHolderName("User8");
b8.setBalance(8000);
b8.setActive(false);

System.out.println("Id: " + b8.getBankId());
System.out.println("Bank: " + b8.getBankName());
System.out.println("Branch: " + b8.getBranchName());
System.out.println("IFSC: " + b8.getIfscCode());
System.out.println("Holder: " + b8.getAccountHolderName());
System.out.println("Balance: " + b8.getBalance());
System.out.println("Active: " + b8.isActive());
System.out.println("--------------------------------");

Bank b9 = new Bank();
b9.setBankId(9);
b9.setBankName("Axis");
b9.setBranchName("Branch9");
b9.setIfscCode("IFSC009");
b9.setAccountHolderName("User9");
b9.setBalance(9000);
b9.setActive(true);

System.out.println("Id: " + b9.getBankId());
System.out.println("Bank: " + b9.getBankName());
System.out.println("Branch: " + b9.getBranchName());
System.out.println("IFSC: " + b9.getIfscCode());
System.out.println("Holder: " + b9.getAccountHolderName());
System.out.println("Balance: " + b9.getBalance());
System.out.println("Active: " + b9.isActive());
System.out.println("--------------------------------");

Bank b10 = new Bank();
b10.setBankId(10);
b10.setBankName("Canara");
b10.setBranchName("Branch10");
b10.setIfscCode("IFSC010");
b10.setAccountHolderName("User10");
b10.setBalance(10000);
b10.setActive(false);

System.out.println("Id: " + b10.getBankId());
System.out.println("Bank: " + b10.getBankName());
System.out.println("Branch: " + b10.getBranchName());
System.out.println("IFSC: " + b10.getIfscCode());
System.out.println("Holder: " + b10.getAccountHolderName());
System.out.println("Balance: " + b10.getBalance());
System.out.println("Active: " + b10.isActive());
System.out.println("--------------------------------");

Bank b11 = new Bank();
b11.setBankId(11);
b11.setBankName("SBI");
b11.setBranchName("Branch11");
b11.setIfscCode("IFSC011");
b11.setAccountHolderName("User11");
b11.setBalance(11000);
b11.setActive(true);

System.out.println("Id: " + b11.getBankId());
System.out.println("Bank: " + b11.getBankName());
System.out.println("Branch: " + b11.getBranchName());
System.out.println("IFSC: " + b11.getIfscCode());
System.out.println("Holder: " + b11.getAccountHolderName());
System.out.println("Balance: " + b11.getBalance());
System.out.println("Active: " + b11.isActive());
System.out.println("--------------------------------");

Bank b12 = new Bank();
b12.setBankId(12);
b12.setBankName("HDFC");
b12.setBranchName("Branch12");
b12.setIfscCode("IFSC012");
b12.setAccountHolderName("User12");
b12.setBalance(12000);
b12.setActive(false);

System.out.println("Id: " + b12.getBankId());
System.out.println("Bank: " + b12.getBankName());
System.out.println("Branch: " + b12.getBranchName());
System.out.println("IFSC: " + b12.getIfscCode());
System.out.println("Holder: " + b12.getAccountHolderName());
System.out.println("Balance: " + b12.getBalance());
System.out.println("Active: " + b12.isActive());
System.out.println("--------------------------------");

Bank b13 = new Bank();
b13.setBankId(13);
b13.setBankName("ICICI");
b13.setBranchName("Branch13");
b13.setIfscCode("IFSC013");
b13.setAccountHolderName("User13");
b13.setBalance(13000);
b13.setActive(true);

System.out.println("Id: " + b13.getBankId());
System.out.println("Bank: " + b13.getBankName());
System.out.println("Branch: " + b13.getBranchName());
System.out.println("IFSC: " + b13.getIfscCode());
System.out.println("Holder: " + b13.getAccountHolderName());
System.out.println("Balance: " + b13.getBalance());
System.out.println("Active: " + b13.isActive());
System.out.println("--------------------------------");

Bank b14 = new Bank();
b14.setBankId(14);
b14.setBankName("Axis");
b14.setBranchName("Branch14");
b14.setIfscCode("IFSC014");
b14.setAccountHolderName("User14");
b14.setBalance(14000);
b14.setActive(false);

System.out.println("Id: " + b14.getBankId());
System.out.println("Bank: " + b14.getBankName());
System.out.println("Branch: " + b14.getBranchName());
System.out.println("IFSC: " + b14.getIfscCode());
System.out.println("Holder: " + b14.getAccountHolderName());
System.out.println("Balance: " + b14.getBalance());
System.out.println("Active: " + b14.isActive());
System.out.println("--------------------------------");

Bank b15 = new Bank();
b15.setBankId(15);
b15.setBankName("Canara");
b15.setBranchName("Branch15");
b15.setIfscCode("IFSC015");
b15.setAccountHolderName("User15");
b15.setBalance(15000);
b15.setActive(true);

System.out.println("Id: " + b15.getBankId());
System.out.println("Bank: " + b15.getBankName());
System.out.println("Branch: " + b15.getBranchName());
System.out.println("IFSC: " + b15.getIfscCode());
System.out.println("Holder: " + b15.getAccountHolderName());
System.out.println("Balance: " + b15.getBalance());
System.out.println("Active: " + b15.isActive());
System.out.println("--------------------------------");

Bank b16 = new Bank();
b16.setBankId(16);
b16.setBankName("SBI");
b16.setBranchName("Branch16");
b16.setIfscCode("IFSC016");
b16.setAccountHolderName("User16");
b16.setBalance(16000);
b16.setActive(false);

System.out.println("Id: " + b16.getBankId());
System.out.println("Bank: " + b16.getBankName());
System.out.println("Branch: " + b16.getBranchName());
System.out.println("IFSC: " + b16.getIfscCode());
System.out.println("Holder: " + b16.getAccountHolderName());
System.out.println("Balance: " + b16.getBalance());
System.out.println("Active: " + b16.isActive());
System.out.println("--------------------------------");

Bank b17 = new Bank();
b17.setBankId(17);
b17.setBankName("HDFC");
b17.setBranchName("Branch17");
b17.setIfscCode("IFSC017");
b17.setAccountHolderName("User17");
b17.setBalance(17000);
b17.setActive(true);

System.out.println("Id: " + b17.getBankId());
System.out.println("Bank: " + b17.getBankName());
System.out.println("Branch: " + b17.getBranchName());
System.out.println("IFSC: " + b17.getIfscCode());
System.out.println("Holder: " + b17.getAccountHolderName());
System.out.println("Balance: " + b17.getBalance());
System.out.println("Active: " + b17.isActive());
System.out.println("--------------------------------");

Bank b18 = new Bank();
b18.setBankId(18);
b18.setBankName("ICICI");
b18.setBranchName("Branch18");
b18.setIfscCode("IFSC018");
b18.setAccountHolderName("User18");
b18.setBalance(18000);
b18.setActive(false);

System.out.println("Id: " + b18.getBankId());
System.out.println("Bank: " + b18.getBankName());
System.out.println("Branch: " + b18.getBranchName());
System.out.println("IFSC: " + b18.getIfscCode());
System.out.println("Holder: " + b18.getAccountHolderName());
System.out.println("Balance: " + b18.getBalance());
System.out.println("Active: " + b18.isActive());
System.out.println("--------------------------------");

Bank b19 = new Bank();
b19.setBankId(19);
b19.setBankName("Axis");
b19.setBranchName("Branch19");
b19.setIfscCode("IFSC019");
b19.setAccountHolderName("User19");
b19.setBalance(19000);
b19.setActive(true);

System.out.println("Id: " + b19.getBankId());
System.out.println("Bank: " + b19.getBankName());
System.out.println("Branch: " + b19.getBranchName());
System.out.println("IFSC: " + b19.getIfscCode());
System.out.println("Holder: " + b19.getAccountHolderName());
System.out.println("Balance: " + b19.getBalance());
System.out.println("Active: " + b19.isActive());
System.out.println("--------------------------------");

Bank b20 = new Bank();
b20.setBankId(20);
b20.setBankName("Canara");
b20.setBranchName("Branch20");
b20.setIfscCode("IFSC020");
b20.setAccountHolderName("User20");
b20.setBalance(20000);
b20.setActive(false);

System.out.println("Id: " + b20.getBankId());
System.out.println("Bank: " + b20.getBankName());
System.out.println("Branch: " + b20.getBranchName());
System.out.println("IFSC: " + b20.getIfscCode());
System.out.println("Holder: " + b20.getAccountHolderName());
System.out.println("Balance: " + b20.getBalance());
System.out.println("Active: " + b20.isActive());
System.out.println("--------------------------------");

    }
}