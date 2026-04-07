class GoogleRunner {
    public static void main(String[] args) {

        Google g = new Google();

        GoogleAccount acc = new GoogleAccount();
        acc.setId(1601);
        acc.setEmail("google@gmail.com");
        acc.setRecoveryEmail("backup@gmail.com");
        acc.setStorageUsed(1024);
        acc.setTwoFactorEnabled(true);

        System.out.println(g.createAccount(acc));
        g.getDetails();
    }
}
