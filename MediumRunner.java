class MediumRunner {
    public static void main(String[] mediuminfo) {
      Medium medium = new Medium();

        MediumAccount acc = new MediumAccount();
        acc.setId(101);
        acc.setUsername("writer_01");
        acc.setEmail("medium@gmail.com");

        boolean result = medium.createAccount(acc);
        System.out.println("Account created: " + result);

        medium.getDetails();
    }
}



