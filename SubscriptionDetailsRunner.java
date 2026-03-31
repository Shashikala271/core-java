class SubscriptionDetailsRunner {

    public static void main(String[] subscription) {

        System.out.println("Started with Encapsulation.............");

        SubscriptionDetails s1 = new SubscriptionDetails();
        s1.setSubscriptionId(1);
        s1.setUserName("User1");
        s1.setPlanName("Basic");
        s1.setAmount(199);
        s1.setStartDate("01-01-2024");
        s1.setEndDate("01-02-2024");
        s1.setActive(true);

        System.out.println("Id: " + s1.getSubscriptionId());
        System.out.println("User: " + s1.getUserName());
        System.out.println("Plan: " + s1.getPlanName());
        System.out.println("Amount: " + s1.getAmount());
        System.out.println("Start: " + s1.getStartDate());
        System.out.println("End: " + s1.getEndDate());
        System.out.println("Active: " + s1.isActive());
        System.out.println("--------------------------------");

        SubscriptionDetails s2 = new SubscriptionDetails();
        s2.setSubscriptionId(2);
        s2.setUserName("User2");
        s2.setPlanName("Premium");
        s2.setAmount(499);
        s2.setStartDate("02-01-2024");
        s2.setEndDate("02-02-2024");
        s2.setActive(false);

        System.out.println("Id: " + s2.getSubscriptionId());
        System.out.println("User: " + s2.getUserName());
        System.out.println("Plan: " + s2.getPlanName());
        System.out.println("Amount: " + s2.getAmount());
        System.out.println("Start: " + s2.getStartDate());
        System.out.println("End: " + s2.getEndDate());
        System.out.println("Active: " + s2.isActive());
        System.out.println("--------------------------------");

        SubscriptionDetails s3 = new SubscriptionDetails();
        s3.setSubscriptionId(3);
        s3.setUserName("User3");
        s3.setPlanName("Gold");
        s3.setAmount(799);
        s3.setStartDate("03-01-2024");
        s3.setEndDate("03-02-2024");
        s3.setActive(true);

        System.out.println("Id: " + s3.getSubscriptionId());
        System.out.println("User: " + s3.getUserName());
        System.out.println("Plan: " + s3.getPlanName());
        System.out.println("Amount: " + s3.getAmount());
        System.out.println("Start: " + s3.getStartDate());
        System.out.println("End: " + s3.getEndDate());
        System.out.println("Active: " + s3.isActive());
        System.out.println("--------------------------------");

        SubscriptionDetails s4 = new SubscriptionDetails();
        s4.setSubscriptionId(4);
        s4.setUserName("User4");
        s4.setPlanName("Basic");
        s4.setAmount(199);
        s4.setStartDate("04-01-2024");
        s4.setEndDate("04-02-2024");
        s4.setActive(false);

        System.out.println("Id: " + s4.getSubscriptionId());
        System.out.println("User: " + s4.getUserName());
        System.out.println("Plan: " + s4.getPlanName());
        System.out.println("Amount: " + s4.getAmount());
        System.out.println("Start: " + s4.getStartDate());
        System.out.println("End: " + s4.getEndDate());
        System.out.println("Active: " + s4.isActive());
        System.out.println("--------------------------------");

        SubscriptionDetails s5 = new SubscriptionDetails();
        s5.setSubscriptionId(5);
        s5.setUserName("User5");
        s5.setPlanName("Premium");
        s5.setAmount(499);
        s5.setStartDate("05-01-2024");
        s5.setEndDate("05-02-2024");
        s5.setActive(true);

        System.out.println("Id: " + s5.getSubscriptionId());
        System.out.println("User: " + s5.getUserName());
        System.out.println("Plan: " + s5.getPlanName());
        System.out.println("Amount: " + s5.getAmount());
        System.out.println("Start: " + s5.getStartDate());
        System.out.println("End: " + s5.getEndDate());
        System.out.println("Active: " + s5.isActive());
        System.out.println("--------------------------------");
		
		SubscriptionDetails s6 = new SubscriptionDetails();
s6.setSubscriptionId(6);
s6.setUserName("User6");
s6.setPlanName("Gold");
s6.setAmount(600);
s6.setStartDate("06-01-2024");
s6.setEndDate("06-02-2024");
s6.setActive(false);

System.out.println("Id: " + s6.getSubscriptionId());
System.out.println("User: " + s6.getUserName());
System.out.println("Plan: " + s6.getPlanName());
System.out.println("Amount: " + s6.getAmount());
System.out.println("Start: " + s6.getStartDate());
System.out.println("End: " + s6.getEndDate());
System.out.println("Active: " + s6.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s7 = new SubscriptionDetails();
s7.setSubscriptionId(7);
s7.setUserName("User7");
s7.setPlanName("Basic");
s7.setAmount(700);
s7.setStartDate("07-01-2024");
s7.setEndDate("07-02-2024");
s7.setActive(true);

System.out.println("Id: " + s7.getSubscriptionId());
System.out.println("User: " + s7.getUserName());
System.out.println("Plan: " + s7.getPlanName());
System.out.println("Amount: " + s7.getAmount());
System.out.println("Start: " + s7.getStartDate());
System.out.println("End: " + s7.getEndDate());
System.out.println("Active: " + s7.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s8 = new SubscriptionDetails();
s8.setSubscriptionId(8);
s8.setUserName("User8");
s8.setPlanName("Premium");
s8.setAmount(800);
s8.setStartDate("08-01-2024");
s8.setEndDate("08-02-2024");
s8.setActive(false);

System.out.println("Id: " + s8.getSubscriptionId());
System.out.println("User: " + s8.getUserName());
System.out.println("Plan: " + s8.getPlanName());
System.out.println("Amount: " + s8.getAmount());
System.out.println("Start: " + s8.getStartDate());
System.out.println("End: " + s8.getEndDate());
System.out.println("Active: " + s8.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s9 = new SubscriptionDetails();
s9.setSubscriptionId(9);
s9.setUserName("User9");
s9.setPlanName("Gold");
s9.setAmount(900);
s9.setStartDate("09-01-2024");
s9.setEndDate("09-02-2024");
s9.setActive(true);

System.out.println("Id: " + s9.getSubscriptionId());
System.out.println("User: " + s9.getUserName());
System.out.println("Plan: " + s9.getPlanName());
System.out.println("Amount: " + s9.getAmount());
System.out.println("Start: " + s9.getStartDate());
System.out.println("End: " + s9.getEndDate());
System.out.println("Active: " + s9.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s10 = new SubscriptionDetails();
s10.setSubscriptionId(10);
s10.setUserName("User10");
s10.setPlanName("Basic");
s10.setAmount(1000);
s10.setStartDate("10-01-2024");
s10.setEndDate("10-02-2024");
s10.setActive(false);

System.out.println("Id: " + s10.getSubscriptionId());
System.out.println("User: " + s10.getUserName());
System.out.println("Plan: " + s10.getPlanName());
System.out.println("Amount: " + s10.getAmount());
System.out.println("Start: " + s10.getStartDate());
System.out.println("End: " + s10.getEndDate());
System.out.println("Active: " + s10.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s11 = new SubscriptionDetails();
s11.setSubscriptionId(11);
s11.setUserName("User11");
s11.setPlanName("Premium");
s11.setAmount(1100);
s11.setStartDate("11-01-2024");
s11.setEndDate("11-02-2024");
s11.setActive(true);

System.out.println("Id: " + s11.getSubscriptionId());
System.out.println("User: " + s11.getUserName());
System.out.println("Plan: " + s11.getPlanName());
System.out.println("Amount: " + s11.getAmount());
System.out.println("Start: " + s11.getStartDate());
System.out.println("End: " + s11.getEndDate());
System.out.println("Active: " + s11.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s12 = new SubscriptionDetails();
s12.setSubscriptionId(12);
s12.setUserName("User12");
s12.setPlanName("Gold");
s12.setAmount(1200);
s12.setStartDate("12-01-2024");
s12.setEndDate("12-02-2024");
s12.setActive(false);

System.out.println("Id: " + s12.getSubscriptionId());
System.out.println("User: " + s12.getUserName());
System.out.println("Plan: " + s12.getPlanName());
System.out.println("Amount: " + s12.getAmount());
System.out.println("Start: " + s12.getStartDate());
System.out.println("End: " + s12.getEndDate());
System.out.println("Active: " + s12.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s13 = new SubscriptionDetails();
s13.setSubscriptionId(13);
s13.setUserName("User13");
s13.setPlanName("Basic");
s13.setAmount(1300);
s13.setStartDate("13-01-2024");
s13.setEndDate("13-02-2024");
s13.setActive(true);

System.out.println("Id: " + s13.getSubscriptionId());
System.out.println("User: " + s13.getUserName());
System.out.println("Plan: " + s13.getPlanName());
System.out.println("Amount: " + s13.getAmount());
System.out.println("Start: " + s13.getStartDate());
System.out.println("End: " + s13.getEndDate());
System.out.println("Active: " + s13.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s14 = new SubscriptionDetails();
s14.setSubscriptionId(14);
s14.setUserName("User14");
s14.setPlanName("Premium");
s14.setAmount(1400);
s14.setStartDate("14-01-2024");
s14.setEndDate("14-02-2024");
s14.setActive(false);

System.out.println("Id: " + s14.getSubscriptionId());
System.out.println("User: " + s14.getUserName());
System.out.println("Plan: " + s14.getPlanName());
System.out.println("Amount: " + s14.getAmount());
System.out.println("Start: " + s14.getStartDate());
System.out.println("End: " + s14.getEndDate());
System.out.println("Active: " + s14.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s15 = new SubscriptionDetails();
s15.setSubscriptionId(15);
s15.setUserName("User15");
s15.setPlanName("Gold");
s15.setAmount(1500);
s15.setStartDate("15-01-2024");
s15.setEndDate("15-02-2024");
s15.setActive(true);

System.out.println("Id: " + s15.getSubscriptionId());
System.out.println("User: " + s15.getUserName());
System.out.println("Plan: " + s15.getPlanName());
System.out.println("Amount: " + s15.getAmount());
System.out.println("Start: " + s15.getStartDate());
System.out.println("End: " + s15.getEndDate());
System.out.println("Active: " + s15.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s16 = new SubscriptionDetails();
s16.setSubscriptionId(16);
s16.setUserName("User16");
s16.setPlanName("Basic");
s16.setAmount(1600);
s16.setStartDate("16-01-2024");
s16.setEndDate("16-02-2024");
s16.setActive(false);

System.out.println("Id: " + s16.getSubscriptionId());
System.out.println("User: " + s16.getUserName());
System.out.println("Plan: " + s16.getPlanName());
System.out.println("Amount: " + s16.getAmount());
System.out.println("Start: " + s16.getStartDate());
System.out.println("End: " + s16.getEndDate());
System.out.println("Active: " + s16.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s17 = new SubscriptionDetails();
s17.setSubscriptionId(17);
s17.setUserName("User17");
s17.setPlanName("Premium");
s17.setAmount(1700);
s17.setStartDate("17-01-2024");
s17.setEndDate("17-02-2024");
s17.setActive(true);

System.out.println("Id: " + s17.getSubscriptionId());
System.out.println("User: " + s17.getUserName());
System.out.println("Plan: " + s17.getPlanName());
System.out.println("Amount: " + s17.getAmount());
System.out.println("Start: " + s17.getStartDate());
System.out.println("End: " + s17.getEndDate());
System.out.println("Active: " + s17.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s18 = new SubscriptionDetails();
s18.setSubscriptionId(18);
s18.setUserName("User18");
s18.setPlanName("Gold");
s18.setAmount(1800);
s18.setStartDate("18-01-2024");
s18.setEndDate("18-02-2024");
s18.setActive(false);

System.out.println("Id: " + s18.getSubscriptionId());
System.out.println("User: " + s18.getUserName());
System.out.println("Plan: " + s18.getPlanName());
System.out.println("Amount: " + s18.getAmount());
System.out.println("Start: " + s18.getStartDate());
System.out.println("End: " + s18.getEndDate());
System.out.println("Active: " + s18.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s19 = new SubscriptionDetails();
s19.setSubscriptionId(19);
s19.setUserName("User19");
s19.setPlanName("Basic");
s19.setAmount(1900);
s19.setStartDate("19-01-2024");
s19.setEndDate("19-02-2024");
s19.setActive(true);

System.out.println("Id: " + s19.getSubscriptionId());
System.out.println("User: " + s19.getUserName());
System.out.println("Plan: " + s19.getPlanName());
System.out.println("Amount: " + s19.getAmount());
System.out.println("Start: " + s19.getStartDate());
System.out.println("End: " + s19.getEndDate());
System.out.println("Active: " + s19.isActive());
System.out.println("--------------------------------");

SubscriptionDetails s20 = new SubscriptionDetails();
s20.setSubscriptionId(20);
s20.setUserName("User20");
s20.setPlanName("Premium");
s20.setAmount(2000);
s20.setStartDate("20-01-2024");
s20.setEndDate("20-02-2024");
s20.setActive(false);

System.out.println("Id: " + s20.getSubscriptionId());
System.out.println("User: " + s20.getUserName());
System.out.println("Plan: " + s20.getPlanName());
System.out.println("Amount: " + s20.getAmount());
System.out.println("Start: " + s20.getStartDate());
System.out.println("End: " + s20.getEndDate());
System.out.println("Active: " + s20.isActive());
System.out.println("--------------------------------");

    }
}