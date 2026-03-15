class HospitalRunner {
    public static void main(String[] hospitalinfo) {
        
        Hospital h1 = new Hospital();
        h1.hospitalId = 1;
        h1.hospitalName = "Ram Hospital";

       
        Doctor doctor = new Doctor();
        doctor.doctorId = 2;
        doctor.doctorName = "Ram";
        doctor.specialization = "Physician";
        doctor.experience = "40 years";
        doctor.fees = 3000;

        
        h1.doctor = doctor;

        
        h1.getHospitalDetails();
		
		
		Hospital h2= new Hospital();
		h2.hospitalId=3;
		h2.hospitalName="Fortis Hospital";
		
		Doctor d2=new Doctor();
		d2.doctorId=2;
		d2.doctorName="Dr.Arun";
		d2.specialization="Cancer Surgen";
		d2.experience="20 years";
		d2.fees=4000;
		
		h2.doctor=d2;
		
		h2.getHospitalDetails();
    }
}