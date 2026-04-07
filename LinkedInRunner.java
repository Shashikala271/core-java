class LinkedInRunner {
    public static void main(String[] link) {
        LinkedIn ln = new LinkedIn();

        LinkedInAccount acc = new LinkedInAccount();
        acc.setId(301);
        acc.setName("Shashi");
        acc.setEmail("ln@gmail.com");
        acc.setCompany("Infosys");
        acc.setJobTitle("Developer");

        boolean result = ln.createAccount(acc);
        System.out.println(result);

        ln.getDetails();
    }
}



