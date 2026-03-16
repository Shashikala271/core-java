class Formula1Runner {

    public static void main(String[] start) {

        Franchise franchise = new Franchise(
        101,
        "Ferrari Team",
        "Ferrari Group",
        "Italy",
        "Maranello",
        1929,
        16,
        2,
        2,
        "Fred Vasseur",
        true,
        true,
        true,
        "Ferrari",
        2000000000,
        20,
        "Shell",
        240,
        "SF-24",
        "Active"
        );

        Formula1 formula1 = new Formula1(
        1,
        "Formula One",
        "FIA",
        "London",
        "UK",
        1950,
        10,
        20,
        24,
        "Max Verstappen",
        true,
        true,
        true,
        true,
        "www.formula1.com",
        "Sky Sports",
        500000000,
        5,
        "Motorsport",
        "Active",
        franchise
        );

        formula1.getFormulaDetails();
    }
}