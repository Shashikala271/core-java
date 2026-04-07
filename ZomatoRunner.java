class ZomatoRunner {
    public static void main(String[] zo) {

        Zomato z = new Zomato();

        ZomatoAccount acc = new ZomatoAccount();
        acc.setId(2101);
        acc.setName("Foodie");
        acc.setEmail("zomato@gmail.com");
        acc.setLocation("Bangalore");
        acc.setOrders(45);

        System.out.println(z.createAccount(acc));
        z.getDetails();
    }
}


