class VVPuramRunner {

    public static void main(String[] chat) {

        FoodStreet foodStreet = new FoodStreet(
        101,
        "Shree Sweets Stall",
        "Street Food",
        "Gulab Jamun",
        100,
        "Raghavendra",
        2005,
        "Indian",
        true,
        false,
        true,
        true,
        "6 PM",
        "12 AM",
        500,
        5,
        "Holige",
        "High",
        "Bangalore",
        "Active"
        );

        VVPuram vvPuram = new VVPuram(
        1,
        "VV Puram Food Street",
        "Basavanagudi",
        "Bangalore",
        "Karnataka",
        "India",
        1990,
        50,
        2000,
        10000000.0,
        "Street Food",
        true,
        true,
        true,
        true,
        "5 PM",
        "1 AM",
        5,
        "BBMP",
        "Active",
        foodStreet
        );

        vvPuram.getVVPuramDetails();
    }
}