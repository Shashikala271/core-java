class FacebookRunner {
    public static void main(String[] args) {

        Facebook fb = new Facebook();

        FacebookAccount acc = new FacebookAccount();
        acc.setId(1);
        acc.setUsername("Ram");
        acc.setEmail("fb@gmail.com");

        boolean result = fb.createAccount(acc);
        System.out.println("Account created: " + result);
         System.out.println("user name : ");
        fb.getDetails();
    }
}

      