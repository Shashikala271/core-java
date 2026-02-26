class Reception{

static void book(String patientName,String symptom,String email,long mobile) {
System.out.println("The receptionist asking the details: ");
System.out.println("Email of the patient is :"+email);
System.out.println("Mobile number of the patient is : "+mobile);
Hospital.bookAppointment( patientName,symptom);

}


}