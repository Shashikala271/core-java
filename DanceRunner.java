class DanceRunner {

    public static void main(String[] danceform) {

        Form form = new Form(
        101,"Bharatanatyam",
        "India","Tamil Nadu",
        "Classical",50,true,false,false,
        "Traditional","Carnatic",
        1,"Hard",45,
        "Rukmini Devi",
        true,"Adi Tala",
        "Advanced","Mridangam",
        "Acti
        );

        Dance dance = new Dance(
        1,"Indian Classical Dance",
        "India","Traditional",
        8,true,true,true,
        "Cultural","Red",
        1,"Kalakshetra",
        5,true,
        "Natyanjali Festival",
        "Carnatic",
        10,"Classical",
        "Professional",
        "Active",
        form
        );

        dance.getDanceDetails();
    }
}