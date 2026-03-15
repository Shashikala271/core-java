class UniverseEarthRunner {

    public static void main(String[] eart) {

        Universe universe = new Universe();

        universe.universeId = 1;
        universe.universeName = "Observable Universe";
        universe.ageOfUniverse = 13.8;
        universe.discoveredBy = "Edwin Hubble";
        universe.galaxyType = "Spiral";
        universe.totalGalaxies = 2000000000;
        universe.totalStars = 1000000000000L;
        universe.totalPlanets = 500000000000L;
        universe.hasBlackHoles = true;
        universe.hasDarkMatter = true;
        universe.hasDarkEnergy = true;
        universe.largestGalaxy = "IC 1101";
        universe.nearestGalaxy = "Andromeda";
        universe.expansionTheory = "Big Bang";
        universe.famousScientist = "Stephen Hawking";
        universe.observationMethod = "Telescope";
        universe.researchOrganization = "NASA";
        universe.discoveryYear = 1929;
        universe.universeShape = "Flat";
        universe.universeStatus = "Expanding";

        


        Earth earth = new Earth();
        universe.earth=earth;
        earth.planetId = 3;
        earth.planetName = "Earth";
        earth.galaxyName = "Milky Way";
        earth.solarSystem = "Solar System";
        earth.ageOfEarth = 4.5;
        earth.diameter = 12742;
        earth.mass = 5.97;
        earth.numberOfContinents = 7;
        earth.numberOfOceans = 5;
        earth.hasLife = true;
        earth.hasAtmosphere = true;
        earth.hasWater = true;
        earth.largestContinent = "Asia";
        earth.largestOcean = "Pacific Ocean";
        earth.population = 800000000;
        earth.planetType = "Terrestrial";
        earth.rotationPeriod = "24 hours";
        earth.revolutionPeriod = "365 days";
        earth.naturalSatellite = "Moon";
        earth.planetStatus = "Habitable";

        universe.getUniverseDetails();
    }
}