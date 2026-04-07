class ZoomRunner {
    public static void main(String[] run) {
        Zoom z = new Zoom();
        ZoomAccount acc = new ZoomAccount();
        acc.setId(2701);
        acc.setEmail("zoom@gmail.com");
        acc.setMeetings(50);
        acc.setHost(true);
        acc.setPlan("Pro");
        System.out.println(z.createAccount(acc));
        z.getDetails();
    }
}