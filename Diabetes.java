class Diabetes {

    String type;
    int sugarLevel;
    String severity;
    double hba1c;
    String treatment;
    int age;
    String doctor;
    boolean hereditary;
    int yearDetected;
    String country;

    Diabetes(String type, int sugarLevel, String severity, double hba1c,
             String treatment, int age, String doctor, boolean hereditary,
             int yearDetected, String country) {

        this.type = type;
        this.sugarLevel = sugarLevel;
        this.severity = severity;
        this.hba1c = hba1c;
        this.treatment = treatment;
        this.age = age;
        this.doctor = doctor;
        this.hereditary = hereditary;
        this.yearDetected = yearDetected;
        this.country = country;
    }

    void display() {

        System.out.println("Diabetes type is: " + this.type);
        System.out.println("Sugar level is: " + this.sugarLevel);
        System.out.println("Severity level is: " + this.severity);
        System.out.println("HbA1c value is: " + this.hba1c);
        System.out.println("Treatment method: " + this.treatment);
        System.out.println("Patient age: " + this.age);
        System.out.println("Doctor name: " + this.doctor);
        System.out.println("Hereditary condition: " + this.hereditary);
        System.out.println("Year detected: " + this.yearDetected);
        System.out.println("Country: " + this.country);
        System.out.println("----------------------------------");

    }
}