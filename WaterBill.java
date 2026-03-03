class WaterBill{
   
   //states/ ref/properties/ var of bill  
// non static variables   
    double billAmount;
    String billInvoiceNo;
    int    billId;
    String billIssueDate;
	String billDueDate;
    boolean isBillOverDue;
	boolean isLatestBill;
	boolean isFinalBill;

void printDetails(){
	
	System.out.println("Feteching the details....");
	System.out.println("The billAmount is : "+billAmount);
	System.out.println("The billInvoiceNo is: "+billInvoiceNo);
	System.out.println("The billId is :"+billId);
	System.out.println("The billIssueDate: "+billIssueDate);
	System.out.println("The billDueDate : "+billDueDate);
	
	System.out.println("is BillOver Due :"+isBillOverDue);
	System.out.println("isFinalBill : "+isFinalBill);
	System.out.println("isLatestBill :"+isLatestBill);
	
}



WaterBill(){
	System.out.println("WaterBill constructor is invoked..");
	
	
}

}