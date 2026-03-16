class PcRunner {

    public static void main(String[] hard) {

        Hardware hardware = new Hardware(
        101,"Keyboard","Logitech",
        "Input Device","K120",
        2022,1500,
        "Black",0.5,
        false,false,
        "USB",2,
        "Windows",true,
        "Plastic","China",
        5,"Office","Active"
        );

        Pc pc = new Pc(
        1,"Dell","Inspiron",
        "Intel i5",
        16,512,
        "Windows 11",
        "NVIDIA GTX",
        2023,75000,
        true,true,false,
        4,"Silver",
        2.5,2,
        "Desktop",
        "USA",
        "Active",
        hardware
        );

        pc.getPcDetails();
    }
}