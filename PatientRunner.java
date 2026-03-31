class PatientRunner {

    public static void main(String[] patientinfo) {

        System.out.println("Started with Encapsulation.............");

        Patient p1 = new Patient();
        p1.setPatientId(1);
        p1.setPatientName("Patient1");
        p1.setAge(25);
        p1.setDisease("Fever");
        p1.setDoctorName("DoctorA");
        p1.setBillAmount(1000);
        p1.setAdmitted(true);

        System.out.println("Id: " + p1.getPatientId());
        System.out.println("Name: " + p1.getPatientName());
        System.out.println("Age: " + p1.getAge());
        System.out.println("Disease: " + p1.getDisease());
        System.out.println("Doctor: " + p1.getDoctorName());
        System.out.println("Bill: " + p1.getBillAmount());
        System.out.println("Admitted: " + p1.isAdmitted());
        System.out.println("--------------------------------");

        Patient p2 = new Patient();
        p2.setPatientId(2);
        p2.setPatientName("Patient2");
        p2.setAge(30);
        p2.setDisease("Cold");
        p2.setDoctorName("DoctorB");
        p2.setBillAmount(2000);
        p2.setAdmitted(false);

        System.out.println("Id: " + p2.getPatientId());
        System.out.println("Name: " + p2.getPatientName());
        System.out.println("Age: " + p2.getAge());
        System.out.println("Disease: " + p2.getDisease());
        System.out.println("Doctor: " + p2.getDoctorName());
        System.out.println("Bill: " + p2.getBillAmount());
        System.out.println("Admitted: " + p2.isAdmitted());
        System.out.println("--------------------------------");

        Patient p3 = new Patient();
        p3.setPatientId(3);
        p3.setPatientName("Patient3");
        p3.setAge(40);
        p3.setDisease("Diabetes");
        p3.setDoctorName("DoctorC");
        p3.setBillAmount(3000);
        p3.setAdmitted(true);

        System.out.println("Id: " + p3.getPatientId());
        System.out.println("Name: " + p3.getPatientName());
        System.out.println("Age: " + p3.getAge());
        System.out.println("Disease: " + p3.getDisease());
        System.out.println("Doctor: " + p3.getDoctorName());
        System.out.println("Bill: " + p3.getBillAmount());
        System.out.println("Admitted: " + p3.isAdmitted());
        System.out.println("--------------------------------");

        Patient p4 = new Patient();
        p4.setPatientId(4);
        p4.setPatientName("Patient4");
        p4.setAge(50);
        p4.setDisease("BP");
        p4.setDoctorName("DoctorD");
        p4.setBillAmount(4000);
        p4.setAdmitted(false);

        System.out.println("Id: " + p4.getPatientId());
        System.out.println("Name: " + p4.getPatientName());
        System.out.println("Age: " + p4.getAge());
        System.out.println("Disease: " + p4.getDisease());
        System.out.println("Doctor: " + p4.getDoctorName());
        System.out.println("Bill: " + p4.getBillAmount());
        System.out.println("Admitted: " + p4.isAdmitted());
        System.out.println("--------------------------------");

        Patient p5 = new Patient();
        p5.setPatientId(5);
        p5.setPatientName("Patient5");
        p5.setAge(60);
        p5.setDisease("Asthma");
        p5.setDoctorName("DoctorE");
        p5.setBillAmount(5000);
        p5.setAdmitted(true);

        System.out.println("Id: " + p5.getPatientId());
        System.out.println("Name: " + p5.getPatientName());
        System.out.println("Age: " + p5.getAge());
        System.out.println("Disease: " + p5.getDisease());
        System.out.println("Doctor: " + p5.getDoctorName());
        System.out.println("Bill: " + p5.getBillAmount());
        System.out.println("Admitted: " + p5.isAdmitted());
        System.out.println("--------------------------------");
		
		
Patient p6 = new Patient();
p6.setPatientId(6);
p6.setPatientName("Patient6");
p6.setAge(35);
p6.setDisease("Flu");
p6.setDoctorName("DoctorF");
p6.setBillAmount(6000);
p6.setAdmitted(false);

System.out.println("Id: " + p6.getPatientId());
System.out.println("Name: " + p6.getPatientName());
System.out.println("Age: " + p6.getAge());
System.out.println("Disease: " + p6.getDisease());
System.out.println("Doctor: " + p6.getDoctorName());
System.out.println("Bill: " + p6.getBillAmount());
System.out.println("Admitted: " + p6.isAdmitted());
System.out.println("--------------------------------");

Patient p7 = new Patient();
p7.setPatientId(7);
p7.setPatientName("Patient7");
p7.setAge(28);
p7.setDisease("Headache");
p7.setDoctorName("DoctorG");
p7.setBillAmount(7000);
p7.setAdmitted(true);

System.out.println("Id: " + p7.getPatientId());
System.out.println("Name: " + p7.getPatientName());
System.out.println("Age: " + p7.getAge());
System.out.println("Disease: " + p7.getDisease());
System.out.println("Doctor: " + p7.getDoctorName());
System.out.println("Bill: " + p7.getBillAmount());
System.out.println("Admitted: " + p7.isAdmitted());
System.out.println("--------------------------------");

Patient p8 = new Patient();
p8.setPatientId(8);
p8.setPatientName("Patient8");
p8.setAge(45);
p8.setDisease("Allergy");
p8.setDoctorName("DoctorH");
p8.setBillAmount(8000);
p8.setAdmitted(false);

System.out.println("Id: " + p8.getPatientId());
System.out.println("Name: " + p8.getPatientName());
System.out.println("Age: " + p8.getAge());
System.out.println("Disease: " + p8.getDisease());
System.out.println("Doctor: " + p8.getDoctorName());
System.out.println("Bill: " + p8.getBillAmount());
System.out.println("Admitted: " + p8.isAdmitted());
System.out.println("--------------------------------");

Patient p9 = new Patient();
p9.setPatientId(9);
p9.setPatientName("Patient9");
p9.setAge(55);
p9.setDisease("Heart");
p9.setDoctorName("DoctorI");
p9.setBillAmount(9000);
p9.setAdmitted(true);

System.out.println("Id: " + p9.getPatientId());
System.out.println("Name: " + p9.getPatientName());
System.out.println("Age: " + p9.getAge());
System.out.println("Disease: " + p9.getDisease());
System.out.println("Doctor: " + p9.getDoctorName());
System.out.println("Bill: " + p9.getBillAmount());
System.out.println("Admitted: " + p9.isAdmitted());
System.out.println("--------------------------------");

Patient p10 = new Patient();
p10.setPatientId(10);
p10.setPatientName("Patient10");
p10.setAge(32);
p10.setDisease("Fever");
p10.setDoctorName("DoctorJ");
p10.setBillAmount(10000);
p10.setAdmitted(false);

System.out.println("Id: " + p10.getPatientId());
System.out.println("Name: " + p10.getPatientName());
System.out.println("Age: " + p10.getAge());
System.out.println("Disease: " + p10.getDisease());
System.out.println("Doctor: " + p10.getDoctorName());
System.out.println("Bill: " + p10.getBillAmount());
System.out.println("Admitted: " + p10.isAdmitted());
System.out.println("--------------------------------");

Patient p11 = new Patient();
p11.setPatientId(11);
p11.setPatientName("Patient11");
p11.setAge(60);
p11.setDisease("BP");
p11.setDoctorName("DoctorK");
p11.setBillAmount(11000);
p11.setAdmitted(true);

System.out.println("Id: " + p11.getPatientId());
System.out.println("Name: " + p11.getPatientName());
System.out.println("Age: " + p11.getAge());
System.out.println("Disease: " + p11.getDisease());
System.out.println("Doctor: " + p11.getDoctorName());
System.out.println("Bill: " + p11.getBillAmount());
System.out.println("Admitted: " + p11.isAdmitted());
System.out.println("--------------------------------");

Patient p12 = new Patient();
p12.setPatientId(12);
p12.setPatientName("Patient12");
p12.setAge(22);
p12.setDisease("Cold");
p12.setDoctorName("DoctorL");
p12.setBillAmount(12000);
p12.setAdmitted(false);

System.out.println("Id: " + p12.getPatientId());
System.out.println("Name: " + p12.getPatientName());
System.out.println("Age: " + p12.getAge());
System.out.println("Disease: " + p12.getDisease());
System.out.println("Doctor: " + p12.getDoctorName());
System.out.println("Bill: " + p12.getBillAmount());
System.out.println("Admitted: " + p12.isAdmitted());
System.out.println("--------------------------------");

Patient p13 = new Patient();
p13.setPatientId(13);
p13.setPatientName("Patient13");
p13.setAge(48);
p13.setDisease("Diabetes");
p13.setDoctorName("DoctorM");
p13.setBillAmount(13000);
p13.setAdmitted(true);

System.out.println("Id: " + p13.getPatientId());
System.out.println("Name: " + p13.getPatientName());
System.out.println("Age: " + p13.getAge());
System.out.println("Disease: " + p13.getDisease());
System.out.println("Doctor: " + p13.getDoctorName());
System.out.println("Bill: " + p13.getBillAmount());
System.out.println("Admitted: " + p13.isAdmitted());
System.out.println("--------------------------------");

Patient p14 = new Patient();
p14.setPatientId(14);
p14.setPatientName("Patient14");
p14.setAge(38);
p14.setDisease("Asthma");
p14.setDoctorName("DoctorN");
p14.setBillAmount(14000);
p14.setAdmitted(false);

System.out.println("Id: " + p14.getPatientId());
System.out.println("Name: " + p14.getPatientName());
System.out.println("Age: " + p14.getAge());
System.out.println("Disease: " + p14.getDisease());
System.out.println("Doctor: " + p14.getDoctorName());
System.out.println("Bill: " + p14.getBillAmount());
System.out.println("Admitted: " + p14.isAdmitted());
System.out.println("--------------------------------");

Patient p15 = new Patient();
p15.setPatientId(15);
p15.setPatientName("Patient15");
p15.setAge(29);
p15.setDisease("Infection");
p15.setDoctorName("DoctorO");
p15.setBillAmount(15000);
p15.setAdmitted(true);

System.out.println("Id: " + p15.getPatientId());
System.out.println("Name: " + p15.getPatientName());
System.out.println("Age: " + p15.getAge());
System.out.println("Disease: " + p15.getDisease());
System.out.println("Doctor: " + p15.getDoctorName());
System.out.println("Bill: " + p15.getBillAmount());
System.out.println("Admitted: " + p15.isAdmitted());
System.out.println("--------------------------------");

Patient p16 = new Patient();
p16.setPatientId(16);
p16.setPatientName("Patient16");
p16.setAge(41);
p16.setDisease("Allergy");
p16.setDoctorName("DoctorP");
p16.setBillAmount(16000);
p16.setAdmitted(false);

System.out.println("Id: " + p16.getPatientId());
System.out.println("Name: " + p16.getPatientName());
System.out.println("Age: " + p16.getAge());
System.out.println("Disease: " + p16.getDisease());
System.out.println("Doctor: " + p16.getDoctorName());
System.out.println("Bill: " + p16.getBillAmount());
System.out.println("Admitted: " + p16.isAdmitted());
System.out.println("--------------------------------");

Patient p17 = new Patient();
p17.setPatientId(17);
p17.setPatientName("Patient17");
p17.setAge(53);
p17.setDisease("Heart");
p17.setDoctorName("DoctorQ");
p17.setBillAmount(17000);
p17.setAdmitted(true);

System.out.println("Id: " + p17.getPatientId());
System.out.println("Name: " + p17.getPatientName());
System.out.println("Age: " + p17.getAge());
System.out.println("Disease: " + p17.getDisease());
System.out.println("Doctor: " + p17.getDoctorName());
System.out.println("Bill: " + p17.getBillAmount());
System.out.println("Admitted: " + p17.isAdmitted());
System.out.println("--------------------------------");

Patient p18 = new Patient();
p18.setPatientId(18);
p18.setPatientName("Patient18");
p18.setAge(27);
p18.setDisease("Flu");
p18.setDoctorName("DoctorR");
p18.setBillAmount(18000);
p18.setAdmitted(false);

System.out.println("Id: " + p18.getPatientId());
System.out.println("Name: " + p18.getPatientName());
System.out.println("Age: " + p18.getAge());
System.out.println("Disease: " + p18.getDisease());
System.out.println("Doctor: " + p18.getDoctorName());
System.out.println("Bill: " + p18.getBillAmount());
System.out.println("Admitted: " + p18.isAdmitted());
System.out.println("--------------------------------");

Patient p19 = new Patient();
p19.setPatientId(19);
p19.setPatientName("Patient19");
p19.setAge(36);
p19.setDisease("Fever");
p19.setDoctorName("DoctorS");
p19.setBillAmount(19000);
p19.setAdmitted(true);

System.out.println("Id: " + p19.getPatientId());
System.out.println("Name: " + p19.getPatientName());
System.out.println("Age: " + p19.getAge());
System.out.println("Disease: " + p19.getDisease());
System.out.println("Doctor: " + p19.getDoctorName());
System.out.println("Bill: " + p19.getBillAmount());
System.out.println("Admitted: " + p19.isAdmitted());
System.out.println("--------------------------------");

Patient p20 = new Patient();
p20.setPatientId(20);
p20.setPatientName("Patient20");
p20.setAge(44);
p20.setDisease("Cold");
p20.setDoctorName("DoctorT");
p20.setBillAmount(20000);
p20.setAdmitted(false);

System.out.println("Id: " + p20.getPatientId());
System.out.println("Name: " + p20.getPatientName());
System.out.println("Age: " + p20.getAge());
System.out.println("Disease: " + p20.getDisease());
System.out.println("Doctor: " + p20.getDoctorName());
System.out.println("Bill: " + p20.getBillAmount());
System.out.println("Admitted: " + p20.isAdmitted());
System.out.println("--------------------------------");

    }
}