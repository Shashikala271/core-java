class WaterBillRunner{
public static void main(String[] water){


WaterBill bill =new WaterBill();// object creation logic


bill.billId=1;
bill.billInvoiceNo="1A335WR12";
bill.billAmount=7765.00;
bill.isFinalBill=true;
bill.isLatestBill=true;
bill.billIssueDate="03-04-2026";
bill.billDueDate="05-04-2026";
bill.isBillOverDue=false;
System.out.println(bill);
bill.printDetails();


WaterBill secondBill =new WaterBill();
secondBill.billId=2;
secondBill.billAmount=8960.00;
secondBill.isLatestBill=true;
}


}