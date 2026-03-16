class TourismAngadiRunner {

    public static void main(String[] tour) {

        Package pkg = new Package(
        101,
        "Goa Holiday Package",
        "Goa",
        5,
        4,
        25000,
        "Flight",
        "4 Star Hotel",
        true,
        true,
        true,
        "01-Apr-2026",
        "05-Apr-2026",
        20,
        5,
        "Family",
        "TourismAngadi",
        "India",
        "Goa",
        "Active"
        );

        TourismAngadi tourism = new TourismAngadi(
        1,
        "Tourism Angadi",
        "Ramesh Gowda",
        "Bangalore",
        "India",
        2015,
        50,
        100,
        5000000.0,
        "Suresh",
        true,
        true,
        true,
        true,
        "www.tourismangadi.com",
        "support@tourismangadi.com",
        "9876543210",
        5,
        20000,
        "Active",
        pkg
        );

        tourism.getTourismDetails();
    }
}