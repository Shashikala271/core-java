class TrelloRunner {
    public static void main(String[] task) {

        Trello obj = new Trello();

        TrelloAccount acc = new TrelloAccount();
        acc.setId(107);
        acc.setUsername("task_user");
        acc.setEmail("trello@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}


