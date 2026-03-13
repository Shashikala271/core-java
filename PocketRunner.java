class PocketRunner {

    public static void main(String[] args) {

        System.out.println("------ Default Constructor Objects ------");

        Pocket p1 = new Pocket(); p1.type="Front"; p1.size=5; p1.color="Blue";
        Pocket p2 = new Pocket(); p2.type="Back"; p2.size=6; p2.color="Black";
        Pocket p3 = new Pocket(); p3.type="Side"; p3.size=4; p3.color="Brown";
        Pocket p4 = new Pocket(); p4.type="Front"; p4.size=5; p4.color="Grey";
        Pocket p5 = new Pocket(); p5.type="Back"; p5.size=6; p5.color="Blue";

        Pocket p6 = new Pocket(); p6.type="Side"; p6.size=4; p6.color="Black";
        Pocket p7 = new Pocket(); p7.type="Front"; p7.size=5; p7.color="Green";
        Pocket p8 = new Pocket(); p8.type="Back"; p8.size=6; p8.color="White";
        Pocket p9 = new Pocket(); p9.type="Side"; p9.size=4; p9.color="Red";
        Pocket p10 = new Pocket(); p10.type="Front"; p10.size=5; p10.color="Yellow";

        Pocket p11 = new Pocket(); p11.type="Back"; p11.size=6; p11.color="Blue";
        Pocket p12 = new Pocket(); p12.type="Side"; p12.size=4; p12.color="Black";
        Pocket p13 = new Pocket(); p13.type="Front"; p13.size=5; p13.color="Grey";
        Pocket p14 = new Pocket(); p14.type="Back"; p14.size=6; p14.color="Brown";
        Pocket p15 = new Pocket(); p15.type="Side"; p15.size=4; p15.color="Green";

        Pocket p16 = new Pocket(); p16.type="Front"; p16.size=5; p16.color="White";
        Pocket p17 = new Pocket(); p17.type="Back"; p17.size=6; p17.color="Blue";
        Pocket p18 = new Pocket(); p18.type="Side"; p18.size=4; p18.color="Black";
        Pocket p19 = new Pocket(); p19.type="Front"; p19.size=5; p19.color="Grey";
        Pocket p20 = new Pocket(); p20.type="Back"; p20.size=6; p20.color="Brown";

        Pocket p21 = new Pocket(); p21.type="Side"; p21.size=4; p21.color="Red";
        Pocket p22 = new Pocket(); p22.type="Front"; p22.size=5; p22.color="Blue";
        Pocket p23 = new Pocket(); p23.type="Back"; p23.size=6; p23.color="Black";
        Pocket p24 = new Pocket(); p24.type="Side"; p24.size=4; p24.color="Green";
        Pocket p25 = new Pocket(); p25.type="Front"; p25.size=5; p25.color="Grey";


        System.out.println("------ Parameterized Constructor Objects ------");

        Pocket q1 = new Pocket("Front",5,"Blue");
        Pocket q2 = new Pocket("Back",6,"Black");
        Pocket q3 = new Pocket("Side",4,"Brown");
        Pocket q4 = new Pocket("Front",5,"Grey");
        Pocket q5 = new Pocket("Back",6,"Blue");

        Pocket q6 = new Pocket("Side",4,"Black");
        Pocket q7 = new Pocket("Front",5,"Green");
        Pocket q8 = new Pocket("Back",6,"White");
        Pocket q9 = new Pocket("Side",4,"Red");
        Pocket q10 = new Pocket("Front",5,"Yellow");

        Pocket q11 = new Pocket("Back",6,"Blue");
        Pocket q12 = new Pocket("Side",4,"Black");
        Pocket q13 = new Pocket("Front",5,"Grey");
        Pocket q14 = new Pocket("Back",6,"Brown");
        Pocket q15 = new Pocket("Side",4,"Green");

        Pocket q16 = new Pocket("Front",5,"White");
        Pocket q17 = new Pocket("Back",6,"Blue");
        Pocket q18 = new Pocket("Side",4,"Black");
        Pocket q19 = new Pocket("Front",5,"Grey");
        Pocket q20 = new Pocket("Back",6,"Brown");

        Pocket q21 = new Pocket("Side",4,"Red");
        Pocket q22 = new Pocket("Front",5,"Blue");
        Pocket q23 = new Pocket("Back",6,"Black");
        Pocket q24 = new Pocket("Side",4,"Green");
        Pocket q25 = new Pocket("Front",5,"Grey");

    }
}