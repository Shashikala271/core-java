class MuseumRunner {

    public static void main(String[] museuminfo){

        Museum museum = new Museum();

        museum.addHistoricalMonument("Taj Mahal");
        museum.addHistoricalMonument("Red Fort");
        museum.addHistoricalMonument("Qutub Minar");
        museum.addHistoricalMonument("Hampi");
        museum.addHistoricalMonument("Mysore Palace");
        museum.addHistoricalMonument("Charminar");
        museum.addHistoricalMonument("Gateway of India");
        museum.addHistoricalMonument("Konark Sun Temple");
        museum.addHistoricalMonument("Ajanta Caves");
        museum.addHistoricalMonument("Ellora Caves");
        museum.addHistoricalMonument("India Gate");
        museum.addHistoricalMonument("Gol Gumbaz");
        museum.addHistoricalMonument("Victoria Memorial");
        museum.addHistoricalMonument("Meenakshi Temple");
        museum.addHistoricalMonument("Sanchi Stupa");
        museum.addHistoricalMonument("Fatehpur Sikri");

        museum.getHistoricalMonumentDetails();
    }
}