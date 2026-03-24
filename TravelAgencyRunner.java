class TravelAgencyRunner {

    public static void main(String[] travel){

        TravelAgency agency = new TravelAgency();

        agency.addPlace("Paris");
        agency.addPlace("London");
        agency.addPlace("New York");
        agency.addPlace("Tokyo");
        agency.addPlace("Dubai");
        agency.addPlace("Singapore");
        agency.addPlace("Bali");
        agency.addPlace("Switzerland");
        agency.addPlace("Rome");
        agency.addPlace("Sydney");
        agency.addPlace("Maldives");
        agency.addPlace("Goa");
        agency.addPlace("Kerala");
        agency.addPlace("Manali");
        agency.addPlace("Shimla");
        agency.addPlace("Bangalore");
        agency.addPlace("Mysore");

        agency.getPlaceDetails();
    }
}