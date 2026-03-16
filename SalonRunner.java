class SalonRunner {

    public static void main(String[] hair) {

        Service service = new Service(
        101,
        "Haircut",
        "Hair Service",
        300,
        30,
        "Rahul",
        true,
        false,
        false,
        "Scissors, Trimmer",
        "Loreal",
        5,
        "Unisex",
        "Hair",
        20,
        5,
        "Salon",
        "30 Minutes",
        "Regular",
        "Available"
        );

        Salon salon = new Salon(
        1,
        "Style Studio",
        "Ramesh",
        "Indiranagar",
        "Bangalore",
        "India",
        2015,
        10,
        8,
        2000000.0,
        "Suresh",
        true,
        true,
        true,
        true,
        "www.stylestudio.com",
        "info@stylestudio.com",
        "9876543210",
        5,
        "Active",
        service
        );

        salon.getSalonDetails();
    }
}