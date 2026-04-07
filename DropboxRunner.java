class DropboxRunner {
    public static void main(String[] drop) {

        Dropbox obj = new Dropbox();

        DropboxAccount acc = new DropboxAccount();
        acc.setId(105);
        acc.setUsername("cloud_user");
        acc.setEmail("dropbox@gmail.com");

        boolean result = obj.createAccount(acc);
        System.out.println("Account created: " + result);

        obj.getDetails();
    }
}



