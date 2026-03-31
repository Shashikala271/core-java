class TicketDetailsRunner {

    public static void main(String[] ticket) {

        System.out.println("Started with Encapsulation.............");

        TicketDetails t1 = new TicketDetails();
        t1.setTicketId(1);
        t1.setPassengerName("Passenger1");
        t1.setSource("CityA");
        t1.setDestination("CityB");
        t1.setTravelDate("01-01-2026");
        t1.setTicketPrice(1000);
        t1.setConfirmed(true);

        System.out.println("Id: " + t1.getTicketId());
        System.out.println("Name: " + t1.getPassengerName());
        System.out.println("Source: " + t1.getSource());
        System.out.println("Destination: " + t1.getDestination());
        System.out.println("Date: " + t1.getTravelDate());
        System.out.println("Price: " + t1.getTicketPrice());
        System.out.println("Confirmed: " + t1.isConfirmed());
        System.out.println("--------------------------------");

        TicketDetails t2 = new TicketDetails();
        t2.setTicketId(2);
        t2.setPassengerName("Passenger2");
        t2.setSource("CityC");
        t2.setDestination("CityD");
        t2.setTravelDate("02-01-2026");
        t2.setTicketPrice(2000);
        t2.setConfirmed(false);

        System.out.println("Id: " + t2.getTicketId());
        System.out.println("Name: " + t2.getPassengerName());
        System.out.println("Source: " + t2.getSource());
        System.out.println("Destination: " + t2.getDestination());
        System.out.println("Date: " + t2.getTravelDate());
        System.out.println("Price: " + t2.getTicketPrice());
        System.out.println("Confirmed: " + t2.isConfirmed());
        System.out.println("--------------------------------");

        TicketDetails t3 = new TicketDetails();
        t3.setTicketId(3);
        t3.setPassengerName("Passenger3");
        t3.setSource("CityE");
        t3.setDestination("CityF");
        t3.setTravelDate("03-01-2026");
        t3.setTicketPrice(3000);
        t3.setConfirmed(true);

        System.out.println("Id: " + t3.getTicketId());
        System.out.println("Name: " + t3.getPassengerName());
        System.out.println("Source: " + t3.getSource());
        System.out.println("Destination: " + t3.getDestination());
        System.out.println("Date: " + t3.getTravelDate());
        System.out.println("Price: " + t3.getTicketPrice());
        System.out.println("Confirmed: " + t3.isConfirmed());
        System.out.println("--------------------------------");

        TicketDetails t4 = new TicketDetails();
        t4.setTicketId(4);
        t4.setPassengerName("Passenger4");
        t4.setSource("CityG");
        t4.setDestination("CityH");
        t4.setTravelDate("04-01-2026");
        t4.setTicketPrice(4000);
        t4.setConfirmed(false);

        System.out.println("Id: " + t4.getTicketId());
        System.out.println("Name: " + t4.getPassengerName());
        System.out.println("Source: " + t4.getSource());
        System.out.println("Destination: " + t4.getDestination());
        System.out.println("Date: " + t4.getTravelDate());
        System.out.println("Price: " + t4.getTicketPrice());
        System.out.println("Confirmed: " + t4.isConfirmed());
        System.out.println("--------------------------------");

        TicketDetails t5 = new TicketDetails();
        t5.setTicketId(5);
        t5.setPassengerName("Passenger5");
        t5.setSource("CityI");
        t5.setDestination("CityJ");
        t5.setTravelDate("05-01-2026");
        t5.setTicketPrice(5000);
        t5.setConfirmed(true);

        System.out.println("Id: " + t5.getTicketId());
        System.out.println("Name: " + t5.getPassengerName());
        System.out.println("Source: " + t5.getSource());
        System.out.println("Destination: " + t5.getDestination());
        System.out.println("Date: " + t5.getTravelDate());
        System.out.println("Price: " + t5.getTicketPrice());
        System.out.println("Confirmed: " + t5.isConfirmed());
        System.out.println("--------------------------------");
		
		
		TicketDetails t6 = new TicketDetails();
t6.setTicketId(6);
t6.setPassengerName("Passenger6");
t6.setSource("CityK");
t6.setDestination("CityL");
t6.setTravelDate("06-01-2026");
t6.setTicketPrice(6000);
t6.setConfirmed(false);

System.out.println("Id: " + t6.getTicketId());
System.out.println("Name: " + t6.getPassengerName());
System.out.println("Source: " + t6.getSource());
System.out.println("Destination: " + t6.getDestination());
System.out.println("Date: " + t6.getTravelDate());
System.out.println("Price: " + t6.getTicketPrice());
System.out.println("Confirmed: " + t6.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t7 = new TicketDetails();
t7.setTicketId(7);
t7.setPassengerName("Passenger7");
t7.setSource("CityM");
t7.setDestination("CityN");
t7.setTravelDate("07-01-2026");
t7.setTicketPrice(7000);
t7.setConfirmed(true);

System.out.println("Id: " + t7.getTicketId());
System.out.println("Name: " + t7.getPassengerName());
System.out.println("Source: " + t7.getSource());
System.out.println("Destination: " + t7.getDestination());
System.out.println("Date: " + t7.getTravelDate());
System.out.println("Price: " + t7.getTicketPrice());
System.out.println("Confirmed: " + t7.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t8 = new TicketDetails();
t8.setTicketId(8);
t8.setPassengerName("Passenger8");
t8.setSource("CityO");
t8.setDestination("CityP");
t8.setTravelDate("08-01-2026");
t8.setTicketPrice(8000);
t8.setConfirmed(false);

System.out.println("Id: " + t8.getTicketId());
System.out.println("Name: " + t8.getPassengerName());
System.out.println("Source: " + t8.getSource());
System.out.println("Destination: " + t8.getDestination());
System.out.println("Date: " + t8.getTravelDate());
System.out.println("Price: " + t8.getTicketPrice());
System.out.println("Confirmed: " + t8.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t9 = new TicketDetails();
t9.setTicketId(9);
t9.setPassengerName("Passenger9");
t9.setSource("CityQ");
t9.setDestination("CityR");
t9.setTravelDate("09-01-2026");
t9.setTicketPrice(9000);
t9.setConfirmed(true);

System.out.println("Id: " + t9.getTicketId());
System.out.println("Name: " + t9.getPassengerName());
System.out.println("Source: " + t9.getSource());
System.out.println("Destination: " + t9.getDestination());
System.out.println("Date: " + t9.getTravelDate());
System.out.println("Price: " + t9.getTicketPrice());
System.out.println("Confirmed: " + t9.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t10 = new TicketDetails();
t10.setTicketId(10);
t10.setPassengerName("Passenger10");
t10.setSource("CityS");
t10.setDestination("CityT");
t10.setTravelDate("10-01-2026");
t10.setTicketPrice(10000);
t10.setConfirmed(false);

System.out.println("Id: " + t10.getTicketId());
System.out.println("Name: " + t10.getPassengerName());
System.out.println("Source: " + t10.getSource());
System.out.println("Destination: " + t10.getDestination());
System.out.println("Date: " + t10.getTravelDate());
System.out.println("Price: " + t10.getTicketPrice());
System.out.println("Confirmed: " + t10.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t11 = new TicketDetails();
t11.setTicketId(11);
t11.setPassengerName("Passenger11");
t11.setSource("CityU");
t11.setDestination("CityV");
t11.setTravelDate("11-01-2026");
t11.setTicketPrice(11000);
t11.setConfirmed(true);

System.out.println("Id: " + t11.getTicketId());
System.out.println("Name: " + t11.getPassengerName());
System.out.println("Source: " + t11.getSource());
System.out.println("Destination: " + t11.getDestination());
System.out.println("Date: " + t11.getTravelDate());
System.out.println("Price: " + t11.getTicketPrice());
System.out.println("Confirmed: " + t11.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t12 = new TicketDetails();
t12.setTicketId(12);
t12.setPassengerName("Passenger12");
t12.setSource("CityW");
t12.setDestination("CityX");
t12.setTravelDate("12-01-2026");
t12.setTicketPrice(12000);
t12.setConfirmed(false);

System.out.println("Id: " + t12.getTicketId());
System.out.println("Name: " + t12.getPassengerName());
System.out.println("Source: " + t12.getSource());
System.out.println("Destination: " + t12.getDestination());
System.out.println("Date: " + t12.getTravelDate());
System.out.println("Price: " + t12.getTicketPrice());
System.out.println("Confirmed: " + t12.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t13 = new TicketDetails();
t13.setTicketId(13);
t13.setPassengerName("Passenger13");
t13.setSource("CityY");
t13.setDestination("CityZ");
t13.setTravelDate("13-01-2026");
t13.setTicketPrice(13000);
t13.setConfirmed(true);

System.out.println("Id: " + t13.getTicketId());
System.out.println("Name: " + t13.getPassengerName());
System.out.println("Source: " + t13.getSource());
System.out.println("Destination: " + t13.getDestination());
System.out.println("Date: " + t13.getTravelDate());
System.out.println("Price: " + t13.getTicketPrice());
System.out.println("Confirmed: " + t13.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t14 = new TicketDetails();
t14.setTicketId(14);
t14.setPassengerName("Passenger14");
t14.setSource("CityAA");
t14.setDestination("CityBB");
t14.setTravelDate("14-01-2026");
t14.setTicketPrice(14000);
t14.setConfirmed(false);

System.out.println("Id: " + t14.getTicketId());
System.out.println("Name: " + t14.getPassengerName());
System.out.println("Source: " + t14.getSource());
System.out.println("Destination: " + t14.getDestination());
System.out.println("Date: " + t14.getTravelDate());
System.out.println("Price: " + t14.getTicketPrice());
System.out.println("Confirmed: " + t14.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t15 = new TicketDetails();
t15.setTicketId(15);
t15.setPassengerName("Passenger15");
t15.setSource("CityCC");
t15.setDestination("CityDD");
t15.setTravelDate("15-01-2026");
t15.setTicketPrice(15000);
t15.setConfirmed(true);

System.out.println("Id: " + t15.getTicketId());
System.out.println("Name: " + t15.getPassengerName());
System.out.println("Source: " + t15.getSource());
System.out.println("Destination: " + t15.getDestination());
System.out.println("Date: " + t15.getTravelDate());
System.out.println("Price: " + t15.getTicketPrice());
System.out.println("Confirmed: " + t15.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t16 = new TicketDetails();
t16.setTicketId(16);
t16.setPassengerName("Passenger16");
t16.setSource("CityEE");
t16.setDestination("CityFF");
t16.setTravelDate("16-01-2026");
t16.setTicketPrice(16000);
t16.setConfirmed(false);

System.out.println("Id: " + t16.getTicketId());
System.out.println("Name: " + t16.getPassengerName());
System.out.println("Source: " + t16.getSource());
System.out.println("Destination: " + t16.getDestination());
System.out.println("Date: " + t16.getTravelDate());
System.out.println("Price: " + t16.getTicketPrice());
System.out.println("Confirmed: " + t16.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t17 = new TicketDetails();
t17.setTicketId(17);
t17.setPassengerName("Passenger17");
t17.setSource("CityGG");
t17.setDestination("CityHH");
t17.setTravelDate("17-01-2026");
t17.setTicketPrice(17000);
t17.setConfirmed(true);

System.out.println("Id: " + t17.getTicketId());
System.out.println("Name: " + t17.getPassengerName());
System.out.println("Source: " + t17.getSource());
System.out.println("Destination: " + t17.getDestination());
System.out.println("Date: " + t17.getTravelDate());
System.out.println("Price: " + t17.getTicketPrice());
System.out.println("Confirmed: " + t17.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t18 = new TicketDetails();
t18.setTicketId(18);
t18.setPassengerName("Passenger18");
t18.setSource("CityII");
t18.setDestination("CityJJ");
t18.setTravelDate("18-01-2026");
t18.setTicketPrice(18000);
t18.setConfirmed(false);

System.out.println("Id: " + t18.getTicketId());
System.out.println("Name: " + t18.getPassengerName());
System.out.println("Source: " + t18.getSource());
System.out.println("Destination: " + t18.getDestination());
System.out.println("Date: " + t18.getTravelDate());
System.out.println("Price: " + t18.getTicketPrice());
System.out.println("Confirmed: " + t18.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t19 = new TicketDetails();
t19.setTicketId(19);
t19.setPassengerName("Passenger19");
t19.setSource("CityKK");
t19.setDestination("CityLL");
t19.setTravelDate("19-01-2026");
t19.setTicketPrice(19000);
t19.setConfirmed(true);

System.out.println("Id: " + t19.getTicketId());
System.out.println("Name: " + t19.getPassengerName());
System.out.println("Source: " + t19.getSource());
System.out.println("Destination: " + t19.getDestination());
System.out.println("Date: " + t19.getTravelDate());
System.out.println("Price: " + t19.getTicketPrice());
System.out.println("Confirmed: " + t19.isConfirmed());
System.out.println("--------------------------------");

TicketDetails t20 = new TicketDetails();
t20.setTicketId(20);
t20.setPassengerName("Passenger20");
t20.setSource("CityMM");
t20.setDestination("CityNN");
t20.setTravelDate("20-01-2026");
t20.setTicketPrice(20000);
t20.setConfirmed(false);

System.out.println("Id: " + t20.getTicketId());
System.out.println("Name: " + t20.getPassengerName());
System.out.println("Source: " + t20.getSource());
System.out.println("Destination: " + t20.getDestination());
System.out.println("Date: " + t20.getTravelDate());
System.out.println("Price: " + t20.getTicketPrice());
System.out.println("Confirmed: " + t20.isConfirmed());
System.out.println("--------------------------------");

    }
}