class FactoryMachineRunner {

    public static void main(String[] mach) {

        Machine machine = new Machine(
        101,"Lathe Machine","Cutting","TATA",
        500,20,800.5,"Blue",
        true,true,"Steel","LM-500",
        2020,250000,
        "India",3,
        true,"Monthly",
        "Ravi","Active");

        Factory factory = new Factory(
        1,"TATA Manufacturing",
        "Industrial Area",
        "Bangalore",
        "Karnataka",
        "India",
        10,200,500,
        5,
        "9:00 AM","6:00 PM",
        true,true,true,true,
        "Ratan Tata",
        1995,
        "9876543210",
        100000000,
        machine);

        factory.getFactoryDetails();
    }
}