class AsanaRunner {
    public static void main(String[] args) {

        Asana obj = new Asana();

        AsanaAccount acc = new AsanaAccount();
        acc.setId(108);
        acc.setUsername("project_user");
        acc.setEmail("asana@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}



