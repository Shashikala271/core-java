class Hospital{
public static void main(String[] hospital){


String hospitalName = "City Care Hospital";
String chiefDoctor = "Dr. Ramesh";
String location = "Mysore";

String departments[] = {"Cardiology", "Orthopedics", "Pediatrics", "Neurology"};
String doctors[] = {"Dr. Anita", "Dr. Suresh", "Dr. Meena", "Dr. Kiran"};
String facilities[] = {"ICU", "Pharmacy", "Lab", "Ambulance"};

System.out.println("The Hospital name is : "+hospitalName);
System.out.println("The Cheif doctor name is : "+chiefDoctor);
System.out.println("The hospital location: "+location);
System.out.println();
System.out.println("The no of departments are: "+departments.length);
for(String department: departments) System.out.println(department);
System.out.println();
System.out.println("The no of doctors avaliable are : "+doctors.length);
for(String doctor:doctors) System.out.println(doctor);
System.out.println();
System.out.println("The no  of facilities avaliable are: "+facilities.length);
for(String facility: facilities) System.out.println(facility);







}

}