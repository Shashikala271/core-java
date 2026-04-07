class UdemyRunner {
    public static void main(String[] udemy) {

        Udemy obj = new Udemy();

        UdemyAccount acc = new UdemyAccount();
        acc.setId(103);
        acc.setUsername("student_udemy");
        acc.setEmail("udemy@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}



