class MuseumDiamondRunner {

    public static void main(String[] dia) {

        Diamond diamond = new Diamond(
        101,"Koh-i-Noor",
        105.6,"Colorless",
        "VVS1","Brilliant",
        "India",1300,
        1000000000,
        "Oval",
        true,true,true,
        "GIA",
        10,
        "High",
        "British Crown",
        "Famous historical diamond",
        1,
        "Displayed");

        Museum museum = new Museum(
        1,"National History Museum",
        "Central Avenue",
        "London",
        "London",
        "UK",
        5000,
        2000,
        150,
        1857,
        "9:00 AM",
        "6:00 PM",
        true,true,true,true,
        "Dr. James Smith",
        "1234567890",
        20000000,
        "Open",
        diamond);

        museum.getMuseumDetails();
    }
}