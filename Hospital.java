class Hospital{

int hospitalId;
String hospitalName;
//Patient patient;
Doctor doctor;


public void getHospitalDetails(){
	
	System.out.println();
	System.out.println("The Hospital details: ");
	System.out.println("The hospital Id : "+this.hospitalId);
	System.out.println("The hospital Name is :"+this.hospitalName);
	doctor.getDoctorDetails();
}

}