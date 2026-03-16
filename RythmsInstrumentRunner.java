class RythmsInstrumentRunner {

    public static void main(String[] tune) {

        MusicInstrument instrument = new MusicInstrument(
        101,"Guitar","String",
        "Yamaha","Wood",
        15000,3.5,"Brown",
        "Japan",2022,
        false,true,false,
        "Wide","Manual",
        2,"Professional",
        "Medium",1,
        "Available");

        Rythms shop = new Rythms(
        1,"Rythms Music Store",
        "Brigade Road",
        "Bangalore",
        "Karnataka",
        "India",
        500,20,
        100,2010,
        "10:00 AM","9:00 PM",
        true,true,true,true,
        "Ramesh",
        "9876543210",
        20000000,
        "Open",
        instrument);

        shop.getRythmsDetails();
    }
}