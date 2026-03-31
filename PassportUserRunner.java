class PassportUserRunner {

    public static void main(String[] passport) {

        System.out.println("Started with Encapsulation.............");

        PassportUser p1 = new PassportUser();
        p1.setPassportId(1);
        p1.setUserName("User1");
        p1.setNationality("Indian");
        p1.setDateOfBirth("01-01-2000");
        p1.setPassportType("Normal");
        p1.setExpiryDate("01-01-2030");
        p1.setValid(true);

        System.out.println("PassportId: " + p1.getPassportId());
        System.out.println("UserName: " + p1.getUserName());
        System.out.println("Nationality: " + p1.getNationality());
        System.out.println("DOB: " + p1.getDateOfBirth());
        System.out.println("Type: " + p1.getPassportType());
        System.out.println("Expiry: " + p1.getExpiryDate());
        System.out.println("Valid: " + p1.isValid());
        System.out.println("--------------------------------");

        PassportUser p2 = new PassportUser();
        p2.setPassportId(2);
        p2.setUserName("User2");
        p2.setNationality("Indian");
        p2.setDateOfBirth("02-02-2001");
        p2.setPassportType("Tatkal");
        p2.setExpiryDate("02-02-2031");
        p2.setValid(true);

        System.out.println("PassportId: " + p2.getPassportId());
        System.out.println("UserName: " + p2.getUserName());
        System.out.println("Nationality: " + p2.getNationality());
        System.out.println("DOB: " + p2.getDateOfBirth());
        System.out.println("Type: " + p2.getPassportType());
        System.out.println("Expiry: " + p2.getExpiryDate());
        System.out.println("Valid: " + p2.isValid());
        System.out.println("--------------------------------");

        PassportUser p3 = new PassportUser();
        p3.setPassportId(3);
        p3.setUserName("User3");
        p3.setNationality("Indian");
        p3.setDateOfBirth("03-03-2002");
        p3.setPassportType("Normal");
        p3.setExpiryDate("03-03-2032");
        p3.setValid(false);

        System.out.println("PassportId: " + p3.getPassportId());
        System.out.println("UserName: " + p3.getUserName());
        System.out.println("Nationality: " + p3.getNationality());
        System.out.println("DOB: " + p3.getDateOfBirth());
        System.out.println("Type: " + p3.getPassportType());
        System.out.println("Expiry: " + p3.getExpiryDate());
        System.out.println("Valid: " + p3.isValid());
        System.out.println("--------------------------------");

        PassportUser p4 = new PassportUser();
        p4.setPassportId(4);
        p4.setUserName("User4");
        p4.setNationality("Indian");
        p4.setDateOfBirth("04-04-2003");
        p4.setPassportType("Tatkal");
        p4.setExpiryDate("04-04-2033");
        p4.setValid(true);

        System.out.println("PassportId: " + p4.getPassportId());
        System.out.println("UserName: " + p4.getUserName());
        System.out.println("Nationality: " + p4.getNationality());
        System.out.println("DOB: " + p4.getDateOfBirth());
        System.out.println("Type: " + p4.getPassportType());
        System.out.println("Expiry: " + p4.getExpiryDate());
        System.out.println("Valid: " + p4.isValid());
        System.out.println("--------------------------------");

        PassportUser p5 = new PassportUser();
        p5.setPassportId(5);
        p5.setUserName("User5");
        p5.setNationality("Indian");
        p5.setDateOfBirth("05-05-2004");
        p5.setPassportType("Normal");
        p5.setExpiryDate("05-05-2034");
        p5.setValid(false);

        System.out.println("PassportId: " + p5.getPassportId());
        System.out.println("UserName: " + p5.getUserName());
        System.out.println("Nationality: " + p5.getNationality());
        System.out.println("DOB: " + p5.getDateOfBirth());
        System.out.println("Type: " + p5.getPassportType());
        System.out.println("Expiry: " + p5.getExpiryDate());
        System.out.println("Valid: " + p5.isValid());
        System.out.println("--------------------------------");
		
		PassportUser p6 = new PassportUser();
p6.setPassportId(6);
p6.setUserName("User6");
p6.setNationality("Indian");
p6.setDateOfBirth("06-06-2005");
p6.setPassportType("Tatkal");
p6.setExpiryDate("06-06-2035");
p6.setValid(true);

System.out.println("PassportId: " + p6.getPassportId());
System.out.println("UserName: " + p6.getUserName());
System.out.println("Nationality: " + p6.getNationality());
System.out.println("DOB: " + p6.getDateOfBirth());
System.out.println("Type: " + p6.getPassportType());
System.out.println("Expiry: " + p6.getExpiryDate());
System.out.println("Valid: " + p6.isValid());
System.out.println("--------------------------------");

PassportUser p7 = new PassportUser();
p7.setPassportId(7);
p7.setUserName("User7");
p7.setNationality("Indian");
p7.setDateOfBirth("07-07-2006");
p7.setPassportType("Normal");
p7.setExpiryDate("07-07-2036");
p7.setValid(false);

System.out.println("PassportId: " + p7.getPassportId());
System.out.println("UserName: " + p7.getUserName());
System.out.println("Nationality: " + p7.getNationality());
System.out.println("DOB: " + p7.getDateOfBirth());
System.out.println("Type: " + p7.getPassportType());
System.out.println("Expiry: " + p7.getExpiryDate());
System.out.println("Valid: " + p7.isValid());
System.out.println("--------------------------------");

PassportUser p8 = new PassportUser();
p8.setPassportId(8);
p8.setUserName("User8");
p8.setNationality("Indian");
p8.setDateOfBirth("08-08-2007");
p8.setPassportType("Tatkal");
p8.setExpiryDate("08-08-2037");
p8.setValid(true);

System.out.println("PassportId: " + p8.getPassportId());
System.out.println("UserName: " + p8.getUserName());
System.out.println("Nationality: " + p8.getNationality());
System.out.println("DOB: " + p8.getDateOfBirth());
System.out.println("Type: " + p8.getPassportType());
System.out.println("Expiry: " + p8.getExpiryDate());
System.out.println("Valid: " + p8.isValid());
System.out.println("--------------------------------");

PassportUser p9 = new PassportUser();
p9.setPassportId(9);
p9.setUserName("User9");
p9.setNationality("Indian");
p9.setDateOfBirth("09-09-2008");
p9.setPassportType("Normal");
p9.setExpiryDate("09-09-2038");
p9.setValid(false);

System.out.println("PassportId: " + p9.getPassportId());
System.out.println("UserName: " + p9.getUserName());
System.out.println("Nationality: " + p9.getNationality());
System.out.println("DOB: " + p9.getDateOfBirth());
System.out.println("Type: " + p9.getPassportType());
System.out.println("Expiry: " + p9.getExpiryDate());
System.out.println("Valid: " + p9.isValid());
System.out.println("--------------------------------");

PassportUser p10 = new PassportUser();
p10.setPassportId(10);
p10.setUserName("User10");
p10.setNationality("Indian");
p10.setDateOfBirth("10-10-2009");
p10.setPassportType("Tatkal");
p10.setExpiryDate("10-10-2039");
p10.setValid(true);

System.out.println("PassportId: " + p10.getPassportId());
System.out.println("UserName: " + p10.getUserName());
System.out.println("Nationality: " + p10.getNationality());
System.out.println("DOB: " + p10.getDateOfBirth());
System.out.println("Type: " + p10.getPassportType());
System.out.println("Expiry: " + p10.getExpiryDate());
System.out.println("Valid: " + p10.isValid());
System.out.println("--------------------------------");

PassportUser p11 = new PassportUser();
p11.setPassportId(11);
p11.setUserName("User11");
p11.setNationality("Indian");
p11.setDateOfBirth("11-11-2010");
p11.setPassportType("Normal");
p11.setExpiryDate("11-11-2040");
p11.setValid(false);

System.out.println("PassportId: " + p11.getPassportId());
System.out.println("UserName: " + p11.getUserName());
System.out.println("Nationality: " + p11.getNationality());
System.out.println("DOB: " + p11.getDateOfBirth());
System.out.println("Type: " + p11.getPassportType());
System.out.println("Expiry: " + p11.getExpiryDate());
System.out.println("Valid: " + p11.isValid());
System.out.println("--------------------------------");

PassportUser p12 = new PassportUser();
p12.setPassportId(12);
p12.setUserName("User12");
p12.setNationality("Indian");
p12.setDateOfBirth("12-12-2011");
p12.setPassportType("Tatkal");
p12.setExpiryDate("12-12-2041");
p12.setValid(true);

System.out.println("PassportId: " + p12.getPassportId());
System.out.println("UserName: " + p12.getUserName());
System.out.println("Nationality: " + p12.getNationality());
System.out.println("DOB: " + p12.getDateOfBirth());
System.out.println("Type: " + p12.getPassportType());
System.out.println("Expiry: " + p12.getExpiryDate());
System.out.println("Valid: " + p12.isValid());
System.out.println("--------------------------------");

PassportUser p13 = new PassportUser();
p13.setPassportId(13);
p13.setUserName("User13");
p13.setNationality("Indian");
p13.setDateOfBirth("13-01-2012");
p13.setPassportType("Normal");
p13.setExpiryDate("13-01-2042");
p13.setValid(false);

System.out.println("PassportId: " + p13.getPassportId());
System.out.println("UserName: " + p13.getUserName());
System.out.println("Nationality: " + p13.getNationality());
System.out.println("DOB: " + p13.getDateOfBirth());
System.out.println("Type: " + p13.getPassportType());
System.out.println("Expiry: " + p13.getExpiryDate());
System.out.println("Valid: " + p13.isValid());
System.out.println("--------------------------------");

PassportUser p14 = new PassportUser();
p14.setPassportId(14);
p14.setUserName("User14");
p14.setNationality("Indian");
p14.setDateOfBirth("14-02-2013");
p14.setPassportType("Tatkal");
p14.setExpiryDate("14-02-2043");
p14.setValid(true);

System.out.println("PassportId: " + p14.getPassportId());
System.out.println("UserName: " + p14.getUserName());
System.out.println("Nationality: " + p14.getNationality());
System.out.println("DOB: " + p14.getDateOfBirth());
System.out.println("Type: " + p14.getPassportType());
System.out.println("Expiry: " + p14.getExpiryDate());
System.out.println("Valid: " + p14.isValid());
System.out.println("--------------------------------");

PassportUser p15 = new PassportUser();
p15.setPassportId(15);
p15.setUserName("User15");
p15.setNationality("Indian");
p15.setDateOfBirth("15-03-2014");
p15.setPassportType("Normal");
p15.setExpiryDate("15-03-2044");
p15.setValid(false);

System.out.println("PassportId: " + p15.getPassportId());
System.out.println("UserName: " + p15.getUserName());
System.out.println("Nationality: " + p15.getNationality());
System.out.println("DOB: " + p15.getDateOfBirth());
System.out.println("Type: " + p15.getPassportType());
System.out.println("Expiry: " + p15.getExpiryDate());
System.out.println("Valid: " + p15.isValid());
System.out.println("--------------------------------");

PassportUser p16 = new PassportUser();
p16.setPassportId(16);
p16.setUserName("User16");
p16.setNationality("Indian");
p16.setDateOfBirth("16-04-2015");
p16.setPassportType("Tatkal");
p16.setExpiryDate("16-04-2045");
p16.setValid(true);

System.out.println("PassportId: " + p16.getPassportId());
System.out.println("UserName: " + p16.getUserName());
System.out.println("Nationality: " + p16.getNationality());
System.out.println("DOB: " + p16.getDateOfBirth());
System.out.println("Type: " + p16.getPassportType());
System.out.println("Expiry: " + p16.getExpiryDate());
System.out.println("Valid: " + p16.isValid());
System.out.println("--------------------------------");

PassportUser p17 = new PassportUser();
p17.setPassportId(17);
p17.setUserName("User17");
p17.setNationality("Indian");
p17.setDateOfBirth("17-05-2016");
p17.setPassportType("Normal");
p17.setExpiryDate("17-05-2046");
p17.setValid(false);

System.out.println("PassportId: " + p17.getPassportId());
System.out.println("UserName: " + p17.getUserName());
System.out.println("Nationality: " + p17.getNationality());
System.out.println("DOB: " + p17.getDateOfBirth());
System.out.println("Type: " + p17.getPassportType());
System.out.println("Expiry: " + p17.getExpiryDate());
System.out.println("Valid: " + p17.isValid());
System.out.println("--------------------------------");

PassportUser p18 = new PassportUser();
p18.setPassportId(18);
p18.setUserName("User18");
p18.setNationality("Indian");
p18.setDateOfBirth("18-06-2017");
p18.setPassportType("Tatkal");
p18.setExpiryDate("18-06-2047");
p18.setValid(true);

System.out.println("PassportId: " + p18.getPassportId());
System.out.println("UserName: " + p18.getUserName());
System.out.println("Nationality: " + p18.getNationality());
System.out.println("DOB: " + p18.getDateOfBirth());
System.out.println("Type: " + p18.getPassportType());
System.out.println("Expiry: " + p18.getExpiryDate());
System.out.println("Valid: " + p18.isValid());
System.out.println("--------------------------------");

PassportUser p19 = new PassportUser();
p19.setPassportId(19);
p19.setUserName("User19");
p19.setNationality("Indian");
p19.setDateOfBirth("19-07-2018");
p19.setPassportType("Normal");
p19.setExpiryDate("19-07-2048");
p19.setValid(false);

System.out.println("PassportId: " + p19.getPassportId());
System.out.println("UserName: " + p19.getUserName());
System.out.println("Nationality: " + p19.getNationality());
System.out.println("DOB: " + p19.getDateOfBirth());
System.out.println("Type: " + p19.getPassportType());
System.out.println("Expiry: " + p19.getExpiryDate());
System.out.println("Valid: " + p19.isValid());
System.out.println("--------------------------------");

PassportUser p20 = new PassportUser();
p20.setPassportId(20);
p20.setUserName("User20");
p20.setNationality("Indian");
p20.setDateOfBirth("20-08-2019");
p20.setPassportType("Tatkal");
p20.setExpiryDate("20-08-2049");
p20.setValid(true);

System.out.println("PassportId: " + p20.getPassportId());
System.out.println("UserName: " + p20.getUserName());
System.out.println("Nationality: " + p20.getNationality());
System.out.println("DOB: " + p20.getDateOfBirth());
System.out.println("Type: " + p20.getPassportType());
System.out.println("Expiry: " + p20.getExpiryDate());
System.out.println("Valid: " + p20.isValid());
System.out.println("--------------------------------");

    }
}