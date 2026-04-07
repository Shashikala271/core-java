class NetflixRunner {
    public static void main(String[] login) {

        Netflix nf = new Netflix();

        NetflixAccount acc = new NetflixAccount();
        acc.setId(1301);
        acc.setEmail("nf@gmail.com");
        acc.setPlan("Premium");
        acc.setProfiles(4);
        acc.setAutoRenew(true);

        System.out.println(nf.createAccount(acc));
        nf.getDetails();
    }
}



