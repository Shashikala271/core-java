class j {

    public static void main(String[] bucketinfo) {

        System.out.println("----- Default Constructor Objects -----");

        Bucket b1 = new Bucket();  
		b1.brand="Cello"; 
		b1.color="Red";
		b1.capacity=10;
		b1.price=120; 
		b1.plastic=true;
        Bucket b2 = new Bucket(); 
		b2.brand="Milton"; 
		b2.color="Blue";
		b2.capacity=12;
		b2.price=150; 
		b2.plastic=true;
        Bucket b3 = new Bucket();  
		b3.brand="Cello"; 
		b3.color="Green";
		b3.capacity=15; 
		b3.price=180; 
		b3.plastic=true;
        Bucket b4 = new Bucket(); 
		b4.brand="Prestige";
		b4.color="Yellow";
		b4.capacity=10; 
		b4.price=140; 
		b4.plastic=true;
        Bucket b5 = new Bucket(); 
		b5.brand="Prince"; 
		b5.color="Pink";
		b5.capacity=8; 
		b5.price=110;
		b5.plastic=true;

        Bucket b6 = new Bucket(); 
		b6.brand="Cello"; 
		b6.color="Black";
		b6.capacity=9; 
		b6.price=115; 
		b6.plastic=true;
        Bucket b7 = new Bucket(); 
		b7.brand="Milton"; 
		b7.color="White"; 
		b7.capacity=14;
		b7.price=170; 
		b7.plastic=true;
        Bucket b8 = new Bucket();  
		b8.brand="Prince"; 
		b8.color="Orange";
		b8.capacity=11; 
		b8.price=135; 
		b8.plastic=true;
        Bucket b9 = new Bucket(); 
		b9.brand="Cello";
		b9.color="Purple"; 
		b9.capacity=13;
		b9.price=160;
		b9.plastic=true;
        Bucket b10 = new Bucket(); 
		b10.brand="Prestige"; 
		b10.color="Brown";
		b10.capacity=16; 
		b10.price=200;
		b10.plastic=true;

        Bucket b11 = new Bucket(); 
		b11.brand="Prince";
		b11.color="Red";
		b11.capacity=10;
		b11.price=125;
		b11.plastic=true;
        Bucket b12 = new Bucket();
		b12.brand="Milton";
		b12.color="Blue"; 
		b12.capacity=12;
		b12.price=150;
		b12.plastic=true;
        Bucket b13 = new Bucket(); 
		b13.brand="Cello"; 
		b13.color="Green";
		b13.capacity=15;
		b13.price=180; 
		b13.plastic=true;
        Bucket b14 = new Bucket(); 
		b14.brand="Prestige"; 
		b14.color="Yellow";
		b14.capacity=9; 
		b14.price=130;
		b14.plastic=true;
        Bucket b15 = new Bucket();
		b15.brand="Prince"; 
		b15.color="Pink"; 
		b15.capacity=8;
		b15.price=105;
		b15.plastic=true;

        Bucket b16 = new Bucket(); 
		b16.brand="Cello"; 
		b16.color="Black"; 
		b16.capacity=11; 
		b16.price=140; 
		b16.plastic=true;
        Bucket b17 = new Bucket(); 
		b17.brand="Milton"; 
		b17.color="White"; 
		b17.capacity=14; 
		b17.price=175; 
		b17.plastic=true;
        Bucket b18 = new Bucket(); 
		b18.brand="Prince"; 
		b18.color="Orange"; 
		b18.capacity=12; 
		b18.price=150;
		b18.plastic=true;
        Bucket b19 = new Bucket(); 
		b19.brand="Cello"; 
		b19.color="Purple";
		b19.capacity=13;
		b19.price=160; 
		b19.plastic=true;
        Bucket b20 = new Bucket(); 
		b20.brand="Prestige"; 
		b20.color="Brown"; 
		b20.capacity=17; 
		b20.price=210; 
		b20.plastic=true;

        Bucket b21 = new Bucket(); 
		b21.brand="Prince"; 
		b21.color="Red";
		b21.capacity=10; 
		b21.price=120; 
		b21.plastic=true;
        Bucket b22 = new Bucket();
		b22.brand="Milton"; 
		b22.color="Blue"; 
		b22.capacity=12; 
		b22.price=155; 
		b22.plastic=true;
        Bucket b23 = new Bucket(); 
		b23.brand="Cello"; 
		b23.color="Green";
		b23.capacity=15; 
		b23.price=185;
		b23.plastic=true;
        Bucket b24 = new Bucket();
		b24.brand="Prestige";
		b24.color="Yellow"; 
		b24.capacity=9; 
		b24.price=130; 
		b24.plastic=true;
        Bucket b25 = new Bucket(); 
		b25.brand="Prince"; 
		b25.color="Pink"; 
		b25.capacity=8;
		b25.price=110; 
		b25.plastic=true;


        System.out.println("----- Parameterized Constructor Objects -----");

        Bucket p1  = new Bucket("Cello","Red",10,120,true);
        Bucket p2  = new Bucket("Milton","Blue",12,150,true);
        Bucket p3  = new Bucket("Cello","Green",15,180,true);
        Bucket p4  = new Bucket("Prestige","Yellow",10,140,true);
        Bucket p5  = new Bucket("Prince","Pink",8,110,true);

        Bucket p6  = new Bucket("Cello","Black",9,115,true);
        Bucket p7  = new Bucket("Milton","White",14,170,true);
        Bucket p8  = new Bucket("Prince","Orange",11,135,true);
        Bucket p9  = new Bucket("Cello","Purple",13,160,true);
        Bucket p10 = new Bucket("Prestige","Brown",16,200,true);

        Bucket p11 = new Bucket("Prince","Red",10,125,true);
        Bucket p12 = new Bucket("Milton","Blue",12,150,true);
        Bucket p13 = new Bucket("Cello","Green",15,180,true);
        Bucket p14 = new Bucket("Prestige","Yellow",9,130,true);
        Bucket p15 = new Bucket("Prince","Pink",8,105,true);

        Bucket p16 = new Bucket("Cello","Black",11,140,true);
        Bucket p17 = new Bucket("Milton","White",14,175,true);
        Bucket p18 = new Bucket("Prince","Orange",12,150,true);
        Bucket p19 = new Bucket("Cello","Purple",13,160,true);
        Bucket p20 = new Bucket("Prestige","Brown",17,210,true);

        Bucket p21 = new Bucket("Prince","Red",10,120,true);
        Bucket p22 = new Bucket("Milton","Blue",12,155,true);
        Bucket p23 = new Bucket("Cello","Green",15,185,true);
        Bucket p24 = new Bucket("Prestige","Yellow",9,130,true);
        Bucket p25 = new Bucket("Prince","Pink",8,110,true);

    }
}