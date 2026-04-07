class CanvaRunner {
    public static void main(String[] run) {

        Canva obj = new Canva();

        CanvaAccount acc = new CanvaAccount();
        acc.setId(110);
        acc.setUsername("design_user");
        acc.setEmail("canva@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}



