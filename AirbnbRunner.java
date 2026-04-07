class AirbnbRunner {
    public static void main(String[] air) {

        Airbnb ab = new Airbnb();

        AirbnbAccount acc = new AirbnbAccount();
        acc.setId(2201);
        acc.setName("Traveler");
        acc.setEmail("airbnb@gmail.com");
        acc.setBookings(10);
        acc.setHost(false);

        System.out.println(ab.createAccount(acc));
        ab.getDetails();
    }
}



