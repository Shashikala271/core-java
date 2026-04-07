class KhanAcademyRunner {
    public static void main(String[] academy) {

        KhanAcademy obj = new KhanAcademy();

        KhanAcademyAccount acc = new KhanAcademyAccount();
        acc.setId(104);
        acc.setUsername("learner_ka");
        acc.setEmail("ka@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}



