class MeeshoRunner {
    public static void main(String[] shop) {
        Meesho m = new Meesho();
        MeeshoAccount acc = new MeeshoAccount();
        acc.setId(3001);
        acc.setName("Seller");
        acc.setPhone("8888888888");
        acc.setProducts(100);
        acc.setEarnings(50000);
        System.out.println(m.createAccount(acc));
        m.getDetails();
    }
}



