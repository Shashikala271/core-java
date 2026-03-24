class UniverseRunner {

    public static void main(String[] uni){

        Universe universe = new Universe();

        universe.addGalaxy("Milky Way");
        universe.addGalaxy("Andromeda");
        universe.addGalaxy("Triangulum");
        universe.addGalaxy("Whirlpool Galaxy");
        universe.addGalaxy("Sombrero Galaxy");
        universe.addGalaxy("Cartwheel Galaxy");
        universe.addGalaxy("Black Eye Galaxy");
        universe.addGalaxy("Pinwheel Galaxy");
        universe.addGalaxy("Cigar Galaxy");
        universe.addGalaxy("Sunflower Galaxy");
        universe.addGalaxy("Southern Pinwheel Galaxy");
        universe.addGalaxy("Hoag's Object");
        universe.addGalaxy("NGC 1300");
        universe.addGalaxy("Messier 87");
        universe.addGalaxy("Large Magellanic Cloud");
        universe.addGalaxy("Small Magellanic Cloud");
        universe.addGalaxy("Centaurus A");

        universe.getGalaxyDetails();
    }
}