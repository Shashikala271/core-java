class UniverseEarthRunner {

    public static void main(String[] life) {

        Earth earth = new Earth(
        3,"Earth",
        12742,
        5.97,
        9.8,
        510000000,
        148000000,
        361000000,
        800000000,
        195,
        true,true,true,
        "Nitrogen & Oxygen",
        15,
        5,
        7,
        "Milky Way",
        "Solar System",
        "Active");

        Universe universe = new Universe(
        1,"Observable Universe",
        13.8,
        2000000000L,
        1000000000000L,
        800000000000L,
        "IC 1101",
        "Segue 2",
        70.0,
        true,true,true,
        "Edwin Hubble",
        1929,
        "NASA",
        "Astronomical Observation",
        "Hubble Telescope",
        "Cosmic Microwave Background",
        "Dark Energy",
        "Expanding",
        earth);

        universe.getUniverseDetails();
    }
}