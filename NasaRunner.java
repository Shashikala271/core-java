class NasaRunner {

    public static void main(String[] nasainfo) {

        System.out.println("Started with Encapsulation.............");

        Nasa n1 = new Nasa();
        n1.setMissionId(1);
        n1.setMissionName("Apollo11");
        n1.setSpacecraft("SaturnV");
        n1.setLaunchDate("16-07-1969");
        n1.setDestination("Moon");
        n1.setMissionCost(25.4);
        n1.setSuccessful(true);

        System.out.println("Id: " + n1.getMissionId());
        System.out.println("Name: " + n1.getMissionName());
        System.out.println("Spacecraft: " + n1.getSpacecraft());
        System.out.println("Launch: " + n1.getLaunchDate());
        System.out.println("Destination: " + n1.getDestination());
        System.out.println("Cost: " + n1.getMissionCost());
        System.out.println("Success: " + n1.isSuccessful());
        System.out.println("--------------------------------");

        Nasa n2 = new Nasa();
        n2.setMissionId(2);
        n2.setMissionName("MarsRover");
        n2.setSpacecraft("Perseverance");
        n2.setLaunchDate("30-07-2020");
        n2.setDestination("Mars");
        n2.setMissionCost(2.7);
        n2.setSuccessful(true);

        System.out.println("Id: " + n2.getMissionId());
        System.out.println("Name: " + n2.getMissionName());
        System.out.println("Spacecraft: " + n2.getSpacecraft());
        System.out.println("Launch: " + n2.getLaunchDate());
        System.out.println("Destination: " + n2.getDestination());
        System.out.println("Cost: " + n2.getMissionCost());
        System.out.println("Success: " + n2.isSuccessful());
        System.out.println("--------------------------------");

        Nasa n3 = new Nasa();
        n3.setMissionId(3);
        n3.setMissionName("Voyager1");
        n3.setSpacecraft("Voyager");
        n3.setLaunchDate("05-09-1977");
        n3.setDestination("Interstellar");
        n3.setMissionCost(0.9);
        n3.setSuccessful(true);

        System.out.println("Id: " + n3.getMissionId());
        System.out.println("Name: " + n3.getMissionName());
        System.out.println("Spacecraft: " + n3.getSpacecraft());
        System.out.println("Launch: " + n3.getLaunchDate());
        System.out.println("Destination: " + n3.getDestination());
        System.out.println("Cost: " + n3.getMissionCost());
        System.out.println("Success: " + n3.isSuccessful());
        System.out.println("--------------------------------");

        Nasa n4 = new Nasa();
        n4.setMissionId(4);
        n4.setMissionName("Hubble");
        n4.setSpacecraft("SpaceTelescope");
        n4.setLaunchDate("24-04-1990");
        n4.setDestination("Orbit");
        n4.setMissionCost(2.5);
        n4.setSuccessful(true);

        System.out.println("Id: " + n4.getMissionId());
        System.out.println("Name: " + n4.getMissionName());
        System.out.println("Spacecraft: " + n4.getSpacecraft());
        System.out.println("Launch: " + n4.getLaunchDate());
        System.out.println("Destination: " + n4.getDestination());
        System.out.println("Cost: " + n4.getMissionCost());
        System.out.println("Success: " + n4.isSuccessful());
        System.out.println("--------------------------------");

        Nasa n5 = new Nasa();
        n5.setMissionId(5);
        n5.setMissionName("JamesWebb");
        n5.setSpacecraft("JWST");
        n5.setLaunchDate("25-12-2021");
        n5.setDestination("DeepSpace");
        n5.setMissionCost(10.0);
        n5.setSuccessful(true);

        System.out.println("Id: " + n5.getMissionId());
        System.out.println("Name: " + n5.getMissionName());
        System.out.println("Spacecraft: " + n5.getSpacecraft());
        System.out.println("Launch: " + n5.getLaunchDate());
        System.out.println("Destination: " + n5.getDestination());
        System.out.println("Cost: " + n5.getMissionCost());
        System.out.println("Success: " + n5.isSuccessful());
        System.out.println("--------------------------------");

Nasa n6 = new Nasa();
n6.setMissionId(6);
n6.setMissionName("Artemis1");
n6.setSpacecraft("Orion");
n6.setLaunchDate("16-11-2022");
n6.setDestination("Moon");
n6.setMissionCost(4.1);
n6.setSuccessful(true);

System.out.println("Id: " + n6.getMissionId());
System.out.println("Name: " + n6.getMissionName());
System.out.println("Spacecraft: " + n6.getSpacecraft());
System.out.println("Launch: " + n6.getLaunchDate());
System.out.println("Destination: " + n6.getDestination());
System.out.println("Cost: " + n6.getMissionCost());
System.out.println("Success: " + n6.isSuccessful());
System.out.println("--------------------------------");

Nasa n7 = new Nasa();
n7.setMissionId(7);
n7.setMissionName("Apollo13");
n7.setSpacecraft("SaturnV");
n7.setLaunchDate("11-04-1970");
n7.setDestination("Moon");
n7.setMissionCost(3.5);
n7.setSuccessful(false);

System.out.println("Id: " + n7.getMissionId());
System.out.println("Name: " + n7.getMissionName());
System.out.println("Spacecraft: " + n7.getSpacecraft());
System.out.println("Launch: " + n7.getLaunchDate());
System.out.println("Destination: " + n7.getDestination());
System.out.println("Cost: " + n7.getMissionCost());
System.out.println("Success: " + n7.isSuccessful());
System.out.println("--------------------------------");

Nasa n8 = new Nasa();
n8.setMissionId(8);
n8.setMissionName("Chandrayaan1");
n8.setSpacecraft("PSLV");
n8.setLaunchDate("22-10-2008");
n8.setDestination("Moon");
n8.setMissionCost(0.4);
n8.setSuccessful(true);

System.out.println("Id: " + n8.getMissionId());
System.out.println("Name: " + n8.getMissionName());
System.out.println("Spacecraft: " + n8.getSpacecraft());
System.out.println("Launch: " + n8.getLaunchDate());
System.out.println("Destination: " + n8.getDestination());
System.out.println("Cost: " + n8.getMissionCost());
System.out.println("Success: " + n8.isSuccessful());
System.out.println("--------------------------------");

Nasa n9 = new Nasa();
n9.setMissionId(9);
n9.setMissionName("MarsOrbiter");
n9.setSpacecraft("Mangalyaan");
n9.setLaunchDate("05-11-2013");
n9.setDestination("Mars");
n9.setMissionCost(0.07);
n9.setSuccessful(true);

System.out.println("Id: " + n9.getMissionId());
System.out.println("Name: " + n9.getMissionName());
System.out.println("Spacecraft: " + n9.getSpacecraft());
System.out.println("Launch: " + n9.getLaunchDate());
System.out.println("Destination: " + n9.getDestination());
System.out.println("Cost: " + n9.getMissionCost());
System.out.println("Success: " + n9.isSuccessful());
System.out.println("--------------------------------");

Nasa n10 = new Nasa();
n10.setMissionId(10);
n10.setMissionName("Sputnik");
n10.setSpacecraft("R7");
n10.setLaunchDate("04-10-1957");
n10.setDestination("Orbit");
n10.setMissionCost(0.1);
n10.setSuccessful(true);

System.out.println("Id: " + n10.getMissionId());
System.out.println("Name: " + n10.getMissionName());
System.out.println("Spacecraft: " + n10.getSpacecraft());
System.out.println("Launch: " + n10.getLaunchDate());
System.out.println("Destination: " + n10.getDestination());
System.out.println("Cost: " + n10.getMissionCost());
System.out.println("Success: " + n10.isSuccessful());
System.out.println("--------------------------------");

Nasa n11 = new Nasa();
n11.setMissionId(11);
n11.setMissionName("Galileo");
n11.setSpacecraft("Orbiter");
n11.setLaunchDate("18-10-1989");
n11.setDestination("Jupiter");
n11.setMissionCost(1.4);
n11.setSuccessful(true);

System.out.println("Id: " + n11.getMissionId());
System.out.println("Name: " + n11.getMissionName());
System.out.println("Spacecraft: " + n11.getSpacecraft());
System.out.println("Launch: " + n11.getLaunchDate());
System.out.println("Destination: " + n11.getDestination());
System.out.println("Cost: " + n11.getMissionCost());
System.out.println("Success: " + n11.isSuccessful());
System.out.println("--------------------------------");

Nasa n12 = new Nasa();
n12.setMissionId(12);
n12.setMissionName("Cassini");
n12.setSpacecraft("SaturnOrbiter");
n12.setLaunchDate("15-10-1997");
n12.setDestination("Saturn");
n12.setMissionCost(3.26);
n12.setSuccessful(true);

System.out.println("Id: " + n12.getMissionId());
System.out.println("Name: " + n12.getMissionName());
System.out.println("Spacecraft: " + n12.getSpacecraft());
System.out.println("Launch: " + n12.getLaunchDate());
System.out.println("Destination: " + n12.getDestination());
System.out.println("Cost: " + n12.getMissionCost());
System.out.println("Success: " + n12.isSuccessful());
System.out.println("--------------------------------");

Nasa n13 = new Nasa();
n13.setMissionId(13);
n13.setMissionName("NewHorizons");
n13.setSpacecraft("Probe");
n13.setLaunchDate("19-01-2006");
n13.setDestination("Pluto");
n13.setMissionCost(0.7);
n13.setSuccessful(true);

System.out.println("Id: " + n13.getMissionId());
System.out.println("Name: " + n13.getMissionName());
System.out.println("Spacecraft: " + n13.getSpacecraft());
System.out.println("Launch: " + n13.getLaunchDate());
System.out.println("Destination: " + n13.getDestination());
System.out.println("Cost: " + n13.getMissionCost());
System.out.println("Success: " + n13.isSuccessful());
System.out.println("--------------------------------");

Nasa n14 = new Nasa();
n14.setMissionId(14);
n14.setMissionName("Skylab");
n14.setSpacecraft("Station");
n14.setLaunchDate("14-05-1973");
n14.setDestination("Orbit");
n14.setMissionCost(2.2);
n14.setSuccessful(true);

System.out.println("Id: " + n14.getMissionId());
System.out.println("Name: " + n14.getMissionName());
System.out.println("Spacecraft: " + n14.getSpacecraft());
System.out.println("Launch: " + n14.getLaunchDate());
System.out.println("Destination: " + n14.getDestination());
System.out.println("Cost: " + n14.getMissionCost());
System.out.println("Success: " + n14.isSuccessful());
System.out.println("--------------------------------");

Nasa n15 = new Nasa();
n15.setMissionId(15);
n15.setMissionName("ISS");
n15.setSpacecraft("Station");
n15.setLaunchDate("20-11-1998");
n15.setDestination("Orbit");
n15.setMissionCost(150.0);
n15.setSuccessful(true);

System.out.println("Id: " + n15.getMissionId());
System.out.println("Name: " + n15.getMissionName());
System.out.println("Spacecraft: " + n15.getSpacecraft());
System.out.println("Launch: " + n15.getLaunchDate());
System.out.println("Destination: " + n15.getDestination());
System.out.println("Cost: " + n15.getMissionCost());
System.out.println("Success: " + n15.isSuccessful());
System.out.println("--------------------------------");

Nasa n16 = new Nasa();
n16.setMissionId(16);
n16.setMissionName("Viking1");
n16.setSpacecraft("Lander");
n16.setLaunchDate("20-08-1975");
n16.setDestination("Mars");
n16.setMissionCost(1.0);
n16.setSuccessful(true);

System.out.println("Id: " + n16.getMissionId());
System.out.println("Name: " + n16.getMissionName());
System.out.println("Spacecraft: " + n16.getSpacecraft());
System.out.println("Launch: " + n16.getLaunchDate());
System.out.println("Destination: " + n16.getDestination());
System.out.println("Cost: " + n16.getMissionCost());
System.out.println("Success: " + n16.isSuccessful());
System.out.println("--------------------------------");

Nasa n17 = new Nasa();
n17.setMissionId(17);
n17.setMissionName("Viking2");
n17.setSpacecraft("Lander");
n17.setLaunchDate("09-09-1975");
n17.setDestination("Mars");
n17.setMissionCost(1.1);
n17.setSuccessful(true);

System.out.println("Id: " + n17.getMissionId());
System.out.println("Name: " + n17.getMissionName());
System.out.println("Spacecraft: " + n17.getSpacecraft());
System.out.println("Launch: " + n17.getLaunchDate());
System.out.println("Destination: " + n17.getDestination());
System.out.println("Cost: " + n17.getMissionCost());
System.out.println("Success: " + n17.isSuccessful());
System.out.println("--------------------------------");

Nasa n18 = new Nasa();
n18.setMissionId(18);
n18.setMissionName("Curiosity");
n18.setSpacecraft("Rover");
n18.setLaunchDate("26-11-2011");
n18.setDestination("Mars");
n18.setMissionCost(2.5);
n18.setSuccessful(true);

System.out.println("Id: " + n18.getMissionId());
System.out.println("Name: " + n18.getMissionName());
System.out.println("Spacecraft: " + n18.getSpacecraft());
System.out.println("Launch: " + n18.getLaunchDate());
System.out.println("Destination: " + n18.getDestination());
System.out.println("Cost: " + n18.getMissionCost());
System.out.println("Success: " + n18.isSuccessful());
System.out.println("--------------------------------");

Nasa n19 = new Nasa();
n19.setMissionId(19);
n19.setMissionName("Insight");
n19.setSpacecraft("Lander");
n19.setLaunchDate("05-05-2018");
n19.setDestination("Mars");
n19.setMissionCost(0.83);
n19.setSuccessful(true);

System.out.println("Id: " + n19.getMissionId());
System.out.println("Name: " + n19.getMissionName());
System.out.println("Spacecraft: " + n19.getSpacecraft());
System.out.println("Launch: " + n19.getLaunchDate());
System.out.println("Destination: " + n19.getDestination());
System.out.println("Cost: " + n19.getMissionCost());
System.out.println("Success: " + n19.isSuccessful());
System.out.println("--------------------------------");

Nasa n20 = new Nasa();
n20.setMissionId(20);
n20.setMissionName("Pioneer10");
n20.setSpacecraft("Probe");
n20.setLaunchDate("02-03-1972");
n20.setDestination("Jupiter");
n20.setMissionCost(0.35);
n20.setSuccessful(true);

System.out.println("Id: " + n20.getMissionId());
System.out.println("Name: " + n20.getMissionName());
System.out.println("Spacecraft: " + n20.getSpacecraft());
System.out.println("Launch: " + n20.getLaunchDate());
System.out.println("Destination: " + n20.getDestination());
System.out.println("Cost: " + n20.getMissionCost());
System.out.println("Success: " + n20.isSuccessful());
System.out.println("--------------------------------");
	}
}