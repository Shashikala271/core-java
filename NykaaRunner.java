class NykaaRunner {
    public static void main(String[] login) {
        Nykaa n = new Nykaa();
        NykaaAccount acc = new NykaaAccount();
        acc.setId(2901);
        acc.setName("BeautyUser");
        acc.setEmail("nykaa@gmail.com");
        acc.setOrders(20);
        acc.setWishlist(15);
        System.out.println(n.createAccount(acc));
        n.getDetails();
    }
}
