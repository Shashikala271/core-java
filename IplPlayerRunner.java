class IplPlayerRunner {

    public static void main(String[] cricket) {

        Player player = new Player(
        7,"MS Dhoni","Chennai Super Kings",
        "Wicket Keeper Batsman",
        "India",42,250,5000,1,
        135.5,38.2,true,true,
        "Right Hand Bat","Right Arm Medium",
        7,"2008","84",
        120,"Active");

        Ipl ipl = new Ipl(
        1,"Indian Premier League",
        "BCCI",
        "India",
        10,74,2024,
        "TATA",
        "Ahmedabad",
        "March 22",
        "May 26",
        true,true,true,true,
        "Arun Dhumal",
        2008,
        "www.iplt20.com",
        200000000,
        "Running",
        player);

        ipl.getIplDetails();
    }
}