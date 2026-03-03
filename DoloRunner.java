class DoloRunner{
public static void main(String[] tablet){

Dolo dolo=new Dolo ();

dolo.medicineName="Dolo";
dolo.dosageInMG=650;
dolo.price=60.00;
dolo.expiryDate="3-04-2026";
dolo.isPrescriptionRequired=true;

System.out.println("The medicineName is: "+dolo.medicineName);
System.out.println("The dosageInMG : "+dolo.dosageInMG);
System.out.println("The price is: "+dolo.price);
System.out.println("The expiryDate is: "+dolo.expiryDate);
System.out.println("Is PrescriptionRequired : "+dolo.isPrescriptionRequired);

}



}