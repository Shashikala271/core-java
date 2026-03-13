class JacketRunner {

    public static void main(String[] jack) {

        System.out.println("----- Default Constructor Objects -----");

        Jacket j1 = new Jacket();  
		j1.brand="Nike"; j1.color="Black"; j1.size=38; j1.price=2500; j1.waterproof=true;
        Jacket j2 = new Jacket();  
		j2.brand="Adidas"; j2.color="Blue"; j2.size=40; j2.price=2700; j2.waterproof=true;
        Jacket j3 = new Jacket();  
		j3.brand="Puma"; j3.color="Red"; j3.size=39; j3.price=2300; j3.waterproof=false;
        Jacket j4 = new Jacket(); 
		j4.brand="Zara"; j4.color="Brown"; j4.size=41; j4.price=3200; j4.waterproof=true;
        Jacket j5 = new Jacket();  
		j5.brand="Levis"; j5.color="Grey"; j5.size=42; j5.price=3000; j5.waterproof=false;

        Jacket j6 = new Jacket();  
		j6.brand="Nike"; j6.color="White"; j6.size=38; j6.price=2600; j6.waterproof=true;
        Jacket j7 = new Jacket();  
		j7.brand="Adidas"; j7.color="Green"; j7.size=40; j7.price=2750; j7.waterproof=true;
        Jacket j8 = new Jacket();  
		j8.brand="Puma"; j8.color="Yellow"; j8.size=39; j8.price=2400; j8.waterproof=false;
        Jacket j9 = new Jacket();  
		j9.brand="Zara"; j9.color="Black"; j9.size=41; j9.price=3300; j9.waterproof=true;
        Jacket j10 = new Jacket(); 
		j10.brand="Levis"; j10.color="Blue"; j10.size=42; j10.price=3100; j10.waterproof=false;

        Jacket j11 = new Jacket(); 
		j11.brand="Nike"; j11.color="Red"; j11.size=38; j11.price=2550; j11.waterproof=true;
        Jacket j12 = new Jacket(); 
		j12.brand="Adidas"; j12.color="Grey"; j12.size=40; j12.price=2800; j12.waterproof=true;
        Jacket j13 = new Jacket(); 
		j13.brand="Puma"; j13.color="Brown"; j13.size=39; j13.price=2350; j13.waterproof=false;
        Jacket j14 = new Jacket(); 
		j14.brand="Zara"; j14.color="White"; j14.size=41; j14.price=3250; j14.waterproof=true;
        Jacket j15 = new Jacket(); 
		j15.brand="Levis"; j15.color="Green"; j15.size=42; j15.price=3050; j15.waterproof=false;

        Jacket j16 = new Jacket(); 
		j16.brand="Nike"; j16.color="Blue"; j16.size=38; j16.price=2500; j16.waterproof=true;
        Jacket j17 = new Jacket(); 
		j17.brand="Adidas"; j17.color="Black"; j17.size=40; j17.price=2700; j17.waterproof=true;
        Jacket j18 = new Jacket(); 
		j18.brand="Puma"; j18.color="Grey"; j18.size=39; j18.price=2400; j18.waterproof=false;
        Jacket j19 = new Jacket(); 
		j19.brand="Zara"; j19.color="Red"; j19.size=41; j19.price=3200; j19.waterproof=true;
        Jacket j20 = new Jacket(); 
		j20.brand="Levis"; j20.color="Yellow"; j20.size=42; j20.price=3000; j20.waterproof=false;

        Jacket j21 = new Jacket(); 
		j21.brand="Nike"; j21.color="Brown"; j21.size=38; j21.price=2600; j21.waterproof=true;
        Jacket j22 = new Jacket(); 
		j22.brand="Adidas"; j22.color="White"; j22.size=40; j22.price=2750; j22.waterproof=true;
        Jacket j23 = new Jacket(); 
		j23.brand="Puma"; j23.color="Green"; j23.size=39; j23.price=2350; j23.waterproof=false;
        Jacket j24 = new Jacket(); 
		j24.brand="Zara"; j24.color="Blue"; j24.size=41; j24.price=3300; j24.waterproof=true;
        Jacket j25 = new Jacket(); 
		j25.brand="Levis"; j25.color="Black"; j25.size=42; j25.price=3100; j25.waterproof=false;


        System.out.println("----- Parameterized Constructor Objects -----");

        Jacket p1  = new Jacket("Nike","Black",38,2500,true);
        Jacket p2  = new Jacket("Adidas","Blue",40,2700,true);
        Jacket p3  = new Jacket("Puma","Red",39,2300,false);
        Jacket p4  = new Jacket("Zara","Brown",41,3200,true);
        Jacket p5  = new Jacket("Levis","Grey",42,3000,false);

        Jacket p6  = new Jacket("Nike","White",38,2600,true);
        Jacket p7  = new Jacket("Adidas","Green",40,2750,true);
        Jacket p8  = new Jacket("Puma","Yellow",39,2400,false);
        Jacket p9  = new Jacket("Zara","Black",41,3300,true);
        Jacket p10 = new Jacket("Levis","Blue",42,3100,false);

        Jacket p11 = new Jacket("Nike","Red",38,2550,true);
        Jacket p12 = new Jacket("Adidas","Grey",40,2800,true);
        Jacket p13 = new Jacket("Puma","Brown",39,2350,false);
        Jacket p14 = new Jacket("Zara","White",41,3250,true);
        Jacket p15 = new Jacket("Levis","Green",42,3050,false);

        Jacket p16 = new Jacket("Nike","Blue",38,2500,true);
        Jacket p17 = new Jacket("Adidas","Black",40,2700,true);
        Jacket p18 = new Jacket("Puma","Grey",39,2400,false);
        Jacket p19 = new Jacket("Zara","Red",41,3200,true);
        Jacket p20 = new Jacket("Levis","Yellow",42,3000,false);

        Jacket p21 = new Jacket("Nike","Brown",38,2600,true);
        Jacket p22 = new Jacket("Adidas","White",40,2750,true);
        Jacket p23 = new Jacket("Puma","Green",39,2350,false);
        Jacket p24 = new Jacket("Zara","Blue",41,3300,true);
        Jacket p25 = new Jacket("Levis","Black",42,3100,false);

    }
}