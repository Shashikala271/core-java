class OlaRunner {
    public static void main(String[] ola) {

        Ola o = new Ola();

        OlaAccount acc = new OlaAccount();
        acc.setId(2401);
        acc.setName("Rider");
        acc.setPhone("9999999999");
        acc.setRides(120);
        acc.setRating(4.5);

        System.out.println(o.createAccount(acc));
        o.getDetails();
    }
}



