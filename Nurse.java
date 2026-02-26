class Nurse{

static void basicCheck(String patientName,String symptom,int bp,boolean sugar)
{
	System.out.println("The Nurse checking the patient: ");
System.out.println("The patientName is: "+patientName);
System.out.println("BP of the patient:  "+bp);
System.out.println("Is sugar level high: "+sugar);
Doctor.treat(patientName,symptom);
}

}