class TrainBogieRunner {

    public static void main(String[] travel) {

        Bogie bogie = new Bogie(
        101,"Sleeper",72,5,
        true,true,true,
        "Blue","ICF",
        2018,45000.5,
        "Steel","Good",
        "Long Route",
        true,20,
        "Passenger","A",
        1500000,
        "Active");

        Train train = new Train(
        1,"Shatabdi Express",
        "Bangalore",
        "Chennai",
        "Express",
        20,1440,120,50,
        "06:00 AM","11:00 AM",
        true,true,true,true,
        "Indian Railways",
        1988,
        "139",
        5000000,
        "Running",
        bogie);

        train.getTrainDetails();
    }
}