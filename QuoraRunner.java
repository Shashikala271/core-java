class QuoraRunner {
    public static void main(String[] run) {
        Quora q = new Quora();
        QuoraAccount acc = new QuoraAccount();
        acc.setId(2601);
        acc.setUsername("reader");
        acc.setEmail("quora@gmail.com");
        acc.setAnswers(100);
        acc.setFollowers(500);
        System.out.println(q.createAccount(acc));
        q.getDetails();
    }
}



