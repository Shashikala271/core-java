class NecklaceRunner{

public static void main(String[] design){

Necklace n1 = new Necklace();
n1.brand="Tanishq"; n1.material="Gold"; n1.color="Yellow"; n1.price=45000;
n1.length=24; n1.weight=20.5; n1.gold=true; n1.silver=false;
n1.design="Floral"; n1.stoneType="Diamond"; n1.stoneCount=12;
n1.manufacturer="Tata"; n1.country="India"; n1.warrantyYears=2;
n1.adjustable=true; n1.shape="Round"; n1.occasion="Wedding";
n1.gender="Women"; n1.finish="Glossy"; n1.stock=20;

Necklace n2 = new Necklace();
n2.brand="Malabar"; n2.material="Gold"; n2.color="Yellow"; n2.price=42000;
n2.length=22; n2.weight=18.3; n2.gold=true; n2.silver=false;
n2.design="Leaf"; n2.stoneType="Ruby"; n2.stoneCount=10;
n2.manufacturer="Malabar"; n2.country="India"; n2.warrantyYears=2;
n2.adjustable=false; n2.shape="Oval"; n2.occasion="Festival";
n2.gender="Women"; n2.finish="Matte"; n2.stock=18;

Necklace n3 = new Necklace();
n3.brand="Kalyan"; n3.material="Silver"; n3.color="Silver"; n3.price=12000;
n3.length=20; n3.weight=15.0; n3.gold=false; n3.silver=true;
n3.design="Chain"; n3.stoneType="None"; n3.stoneCount=0;
n3.manufacturer="Kalyan"; n3.country="India"; n3.warrantyYears=1;
n3.adjustable=true; n3.shape="Round"; n3.occasion="Casual";
n3.gender="Unisex"; n3.finish="Polished"; n3.stock=25;

Necklace n4 = new Necklace();
n4.brand="Joyalukkas"; n4.material="Gold"; n4.color="Yellow"; n4.price=47000;
n4.length=25; n4.weight=21.0; n4.gold=true; n4.silver=false;
n4.design="Peacock"; n4.stoneType="Emerald"; n4.stoneCount=14;
n4.manufacturer="Joyalukkas"; n4.country="India"; n4.warrantyYears=3;
n4.adjustable=false; n4.shape="Round"; n4.occasion="Wedding";
n4.gender="Women"; n4.finish="Glossy"; n4.stock=15;

Necklace n5 = new Necklace();
n5.brand="PCJeweller"; n5.material="Silver"; n5.color="White"; n5.price=11000;
n5.length=20; n5.weight=14.2; n5.gold=false; n5.silver=true;
n5.design="Simple"; n5.stoneType="None"; n5.stoneCount=0;
n5.manufacturer="PCJ"; n5.country="India"; n5.warrantyYears=1;
n5.adjustable=true; n5.shape="Oval"; n5.occasion="Daily";
n5.gender="Unisex"; n5.finish="Matte"; n5.stock=30;

Necklace n6 = new Necklace();
n6.brand="Tanishq"; n6.material="Gold"; n6.color="RoseGold"; n6.price=48000;
n6.length=24; n6.weight=22.0; n6.gold=true; n6.silver=false;
n6.design="Flower"; n6.stoneType="Diamond"; n6.stoneCount=15;
n6.manufacturer="Tata"; n6.country="India"; n6.warrantyYears=2;
n6.adjustable=true; n6.shape="Round"; n6.occasion="Wedding";
n6.gender="Women"; n6.finish="Glossy"; n6.stock=16;

Necklace n7 = new Necklace();
n7.brand="Malabar"; n7.material="Gold"; n7.color="Yellow"; n7.price=43000;
n7.length=23; n7.weight=19.5; n7.gold=true; n7.silver=false;
n7.design="Leaf"; n7.stoneType="Ruby"; n7.stoneCount=9;
n7.manufacturer="Malabar"; n7.country="India"; n7.warrantyYears=2;
n7.adjustable=false; n7.shape="Oval"; n7.occasion="Festival";
n7.gender="Women"; n7.finish="Matte"; n7.stock=17;

Necklace n8 = new Necklace();
n8.brand="Kalyan"; n8.material="Silver"; n8.color="Silver"; n8.price=12500;
n8.length=21; n8.weight=15.8; n8.gold=false; n8.silver=true;
n8.design="Chain"; n8.stoneType="None"; n8.stoneCount=0;
n8.manufacturer="Kalyan"; n8.country="India"; n8.warrantyYears=1;
n8.adjustable=true; n8.shape="Round"; n8.occasion="Casual";
n8.gender="Unisex"; n8.finish="Polished"; n8.stock=28;

Necklace n9 = new Necklace();
n9.brand="Reliance"; n9.material="Gold"; n9.color="Yellow"; n9.price=46000;
n9.length=24; n9.weight=20.0; n9.gold=true; n9.silver=false;
n9.design="Traditional"; n9.stoneType="Diamond"; n9.stoneCount=13;
n9.manufacturer="Reliance"; n9.country="India"; n9.warrantyYears=3;
n9.adjustable=false; n9.shape="Round"; n9.occasion="Wedding";
n9.gender="Women"; n9.finish="Glossy"; n9.stock=14;

Necklace n10 = new Necklace();
n10.brand="BlueStone"; n10.material="Gold"; n10.color="RoseGold"; n10.price=44000;
n10.length=23; n10.weight=19.0; n10.gold=true; n10.silver=false;
n10.design="Modern"; n10.stoneType="Ruby"; n10.stoneCount=11;
n10.manufacturer="BlueStone"; n10.country="India"; n10.warrantyYears=2;
n10.adjustable=true; n10.shape="Oval"; n10.occasion="Party";
n10.gender="Women"; n10.finish="Glossy"; n10.stock=19;

Necklace n11 = new Necklace();
n11.brand="CaratLane"; n11.material="Gold"; n11.color="Yellow"; n11.price=45000;
n11.length=24; n11.weight=20.8; n11.gold=true; n11.silver=false;
n11.design="Floral"; n11.stoneType="Diamond"; n11.stoneCount=12;
n11.manufacturer="CaratLane"; n11.country="India"; n11.warrantyYears=2;
n11.adjustable=true; n11.shape="Round"; n11.occasion="Wedding";
n11.gender="Women"; n11.finish="Glossy"; n11.stock=20;

Necklace n12 = new Necklace();
n12.brand="Titan"; n12.material="Silver"; n12.color="White"; n12.price=13000;
n12.length=21; n12.weight=16.2; n12.gold=false; n12.silver=true;
n12.design="Minimal"; n12.stoneType="None"; n12.stoneCount=0;
n12.manufacturer="Titan"; n12.country="India"; n12.warrantyYears=1;
n12.adjustable=true; n12.shape="Round"; n12.occasion="Casual";
n12.gender="Unisex"; n12.finish="Polished"; n12.stock=27;

Necklace n13 = new Necklace();
n13.brand="GRT"; n13.material="Gold"; n13.color="Yellow"; n13.price=47000;
n13.length=25; n13.weight=21.5; n13.gold=true; n13.silver=false;
n13.design="Temple"; n13.stoneType="Ruby"; n13.stoneCount=14;
n13.manufacturer="GRT Jewellers"; n13.country="India"; n13.warrantyYears=3;
n13.adjustable=false; n13.shape="Round"; n13.occasion="Wedding";
n13.gender="Women"; n13.finish="Glossy"; n13.stock=16;

Necklace n14 = new Necklace();
n14.brand="JosAlukkas"; n14.material="Gold"; n14.color="Yellow"; n14.price=45500;
n14.length=24; n14.weight=20.0; n14.gold=true; n14.silver=false;
n14.design="Classic"; n14.stoneType="Emerald"; n14.stoneCount=10;
n14.manufacturer="JosAlukkas"; n14.country="India"; n14.warrantyYears=2;
n14.adjustable=true; n14.shape="Oval"; n14.occasion="Festival";
n14.gender="Women"; n14.finish="Matte"; n14.stock=18;

Necklace n15 = new Necklace();
n15.brand="Reliance"; n15.material="Silver"; n15.color="Silver"; n15.price=12500;
n15.length=21; n15.weight=15.5; n15.gold=false; n15.silver=true;
n15.design="Chain"; n15.stoneType="None"; n15.stoneCount=0;
n15.manufacturer="Reliance Jewels"; n15.country="India"; n15.warrantyYears=1;
n15.adjustable=true; n15.shape="Round"; n15.occasion="Casual";
n15.gender="Unisex"; n15.finish="Polished"; n15.stock=24;

Necklace n16 = new Necklace();
n16.brand="BlueStone"; n16.material="Gold"; n16.color="RoseGold"; n16.price=46500;
n16.length=23; n16.weight=19.8; n16.gold=true; n16.silver=false;
n16.design="Modern"; n16.stoneType="Diamond"; n16.stoneCount=11;
n16.manufacturer="BlueStone"; n16.country="India"; n16.warrantyYears=2;
n16.adjustable=true; n16.shape="Oval"; n16.occasion="Party";
n16.gender="Women"; n16.finish="Glossy"; n16.stock=14;

Necklace n17 = new Necklace();
n17.brand="CaratLane"; n17.material="Gold"; n17.color="Yellow"; n17.price=44000;
n17.length=22; n17.weight=18.7; n17.gold=true; n17.silver=false;
n17.design="Floral"; n17.stoneType="Ruby"; n17.stoneCount=9;
n17.manufacturer="CaratLane"; n17.country="India"; n17.warrantyYears=2;
n17.adjustable=false; n17.shape="Round"; n17.occasion="Wedding";
n17.gender="Women"; n17.finish="Glossy"; n17.stock=19;

Necklace n18 = new Necklace();
n18.brand="Titan"; n18.material="Silver"; n18.color="White"; n18.price=13500;
n18.length=20; n18.weight=14.5; n18.gold=false; n18.silver=true;
n18.design="Minimal"; n18.stoneType="None"; n18.stoneCount=0;
n18.manufacturer="Titan"; n18.country="India"; n18.warrantyYears=1;
n18.adjustable=true; n18.shape="Round"; n18.occasion="Daily";
n18.gender="Unisex"; n18.finish="Polished"; n18.stock=30;

Necklace n19 = new Necklace();
n19.brand="Tanishq"; n19.material="Gold"; n19.color="Yellow"; n19.price=48000;
n19.length=25; n19.weight=21.2; n19.gold=true; n19.silver=false;
n19.design="Peacock"; n19.stoneType="Diamond"; n19.stoneCount=15;
n19.manufacturer="Tata"; n19.country="India"; n19.warrantyYears=3;
n19.adjustable=false; n19.shape="Round"; n19.occasion="Wedding";
n19.gender="Women"; n19.finish="Glossy"; n19.stock=13;

Necklace n20 = new Necklace();
n20.brand="Malabar"; n20.material="Gold"; n20.color="Yellow"; n20.price=46000;
n20.length=24; n20.weight=20.4; n20.gold=true; n20.silver=false;
n20.design="Leaf"; n20.stoneType="Emerald"; n20.stoneCount=10;
n20.manufacturer="Malabar"; n20.country="India"; n20.warrantyYears=2;
n20.adjustable=false; n20.shape="Oval"; n20.occasion="Festival";
n20.gender="Women"; n20.finish="Matte"; n20.stock=17;

Necklace n21 = new Necklace();
n21.brand="Kalyan"; n21.material="Silver"; n21.color="Silver"; n21.price=12800;
n21.length=21; n21.weight=15.9; n21.gold=false; n21.silver=true;
n21.design="Chain"; n21.stoneType="None"; n21.stoneCount=0;
n21.manufacturer="Kalyan"; n21.country="India"; n21.warrantyYears=1;
n21.adjustable=true; n21.shape="Round"; n21.occasion="Casual";
n21.gender="Unisex"; n21.finish="Polished"; n21.stock=26;

Necklace n22 = new Necklace();
n22.brand="Reliance"; n22.material="Gold"; n22.color="Yellow"; n22.price=47000;
n22.length=24; n22.weight=20.6; n22.gold=true; n22.silver=false;
n22.design="Traditional"; n22.stoneType="Ruby"; n22.stoneCount=12;
n22.manufacturer="Reliance"; n22.country="India"; n22.warrantyYears=3;
n22.adjustable=false; n22.shape="Round"; n22.occasion="Wedding";
n22.gender="Women"; n22.finish="Glossy"; n22.stock=15;

Necklace n23 = new Necklace();
n23.brand="BlueStone"; n23.material="Gold"; n23.color="RoseGold"; n23.price=45500;
n23.length=23; n23.weight=19.6; n23.gold=true; n23.silver=false;
n23.design="Modern"; n23.stoneType="Diamond"; n23.stoneCount=11;
n23.manufacturer="BlueStone"; n23.country="India"; n23.warrantyYears=2;
n23.adjustable=true; n23.shape="Oval"; n23.occasion="Party";
n23.gender="Women"; n23.finish="Glossy"; n23.stock=16;

Necklace n24 = new Necklace();
n24.brand="PCJeweller"; n24.material="Silver"; n24.color="White"; n24.price=12000;
n24.length=20; n24.weight=14.3; n24.gold=false; n24.silver=true;
n24.design="Simple"; n24.stoneType="None"; n24.stoneCount=0;
n24.manufacturer="PCJ"; n24.country="India"; n24.warrantyYears=1;
n24.adjustable=true; n24.shape="Round"; n24.occasion="Daily";
n24.gender="Unisex"; n24.finish="Matte"; n24.stock=29;

Necklace n25 = new Necklace();
n25.brand="CaratLane"; n25.material="Gold"; n25.color="Yellow"; n25.price=46500;
n25.length=24; n25.weight=20.9; n25.gold=true; n25.silver=false;
n25.design="Floral"; n25.stoneType="Diamond"; n25.stoneCount=13;
n25.manufacturer="CaratLane"; n25.country="India"; n25.warrantyYears=2;
n25.adjustable=true; n25.shape="Round"; n25.occasion="Festival";
n25.gender="Women"; n25.finish="Glossy"; n25.stock=21;


System.out.println();

Necklace l1 = new Necklace("Tanishq","Gold","Yellow",45000,24,20.5,true,false,"Floral","Diamond",12,"Tata","India",2,true,"Round","Wedding","Women","Glossy",20);

Necklace l2 = new Necklace("Malabar","Gold","Yellow",42000,22,18.3,true,false,"Leaf","Ruby",10,"Malabar","India",2,false,"Oval","Festival","Women","Matte",18);

Necklace l3 = new Necklace("Kalyan","Silver","Silver",12000,20,15.0,false,true,"Chain","None",0,"Kalyan","India",1,true,"Round","Casual","Unisex","Polished",25);

Necklace l4 = new Necklace("Joyalukkas","Gold","Yellow",47000,25,21.0,true,false,"Peacock","Emerald",14,"Joyalukkas","India",3,false,"Round","Wedding","Women","Glossy",15);

Necklace l5 = new Necklace("PCJeweller","Silver","White",11000,20,14.2,false,true,"Simple","None",0,"PCJ","India",1,true,"Oval","Daily","Unisex","Matte",30);

Necklace l6 = new Necklace("Tanishq","Gold","RoseGold",48000,24,22.0,true,false,"Flower","Diamond",15,"Tata","India",2,true,"Round","Wedding","Women","Glossy",16);

Necklace l7 = new Necklace("Malabar","Gold","Yellow",43000,23,19.5,true,false,"Leaf","Ruby",9,"Malabar","India",2,false,"Oval","Festival","Women","Matte",17);

Necklace l8 = new Necklace("Kalyan","Silver","Silver",12500,21,15.8,false,true,"Chain","None",0,"Kalyan","India",1,true,"Round","Casual","Unisex","Polished",28);

Necklace l9 = new Necklace("Reliance","Gold","Yellow",46000,24,20.0,true,false,"Traditional","Diamond",13,"Reliance","India",3,false,"Round","Wedding","Women","Glossy",14);

Necklace l10 = new Necklace("BlueStone","Gold","RoseGold",44000,23,19.0,true,false,"Modern","Ruby",11,"BlueStone","India",2,true,"Oval","Party","Women","Glossy",19);

Necklace l11 = new Necklace("CaratLane","Gold","Yellow",45000,24,20.8,true,false,"Floral","Diamond",12,"CaratLane","India",2,true,"Round","Wedding","Women","Glossy",20);

Necklace l12 = new Necklace("Titan","Silver","White",13000,21,16.2,false,true,"Minimal","None",0,"Titan","India",1,true,"Round","Casual","Unisex","Polished",27);

Necklace l13 = new Necklace("GRT","Gold","Yellow",47000,25,21.5,true,false,"Temple","Ruby",14,"GRT Jewellers","India",3,false,"Round","Wedding","Women","Glossy",16);

Necklace l14 = new Necklace("JosAlukkas","Gold","Yellow",45500,24,20.0,true,false,"Classic","Emerald",10,"JosAlukkas","India",2,true,"Oval","Festival","Women","Matte",18);

Necklace l15 = new Necklace("Reliance","Silver","Silver",12500,21,15.5,false,true,"Chain","None",0,"Reliance Jewels","India",1,true,"Round","Casual","Unisex","Polished",24);

Necklace l16 = new Necklace("BlueStone","Gold","RoseGold",46500,23,19.8,true,false,"Modern","Diamond",11,"BlueStone","India",2,true,"Oval","Party","Women","Glossy",14);

Necklace l17 = new Necklace("CaratLane","Gold","Yellow",44000,22,18.7,true,false,"Floral","Ruby",9,"CaratLane","India",2,false,"Round","Wedding","Women","Glossy",19);

Necklace l18 = new Necklace("Titan","Silver","White",13500,20,14.5,false,true,"Minimal","None",0,"Titan","India",1,true,"Round","Daily","Unisex","Polished",30);

Necklace l19 = new Necklace("Tanishq","Gold","Yellow",48000,25,21.2,true,false,"Peacock","Diamond",15,"Tata","India",3,false,"Round","Wedding","Women","Glossy",13);

Necklace l20 = new Necklace("Malabar","Gold","Yellow",46000,24,20.4,true,false,"Leaf","Emerald",10,"Malabar","India",2,false,"Oval","Festival","Women","Matte",17);

Necklace l21 = new Necklace("Kalyan","Silver","Silver",12800,21,15.9,false,true,"Chain","None",0,"Kalyan","India",1,true,"Round","Casual","Unisex","Polished",26);

Necklace l22 = new Necklace("Reliance","Gold","Yellow",47000,24,20.6,true,false,"Traditional","Ruby",12,"Reliance","India",3,false,"Round","Wedding","Women","Glossy",15);

Necklace l23 = new Necklace("BlueStone","Gold","RoseGold",45500,23,19.6,true,false,"Modern","Diamond",11,"BlueStone","India",2,true,"Oval","Party","Women","Glossy",16);

Necklace l24 = new Necklace("PCJeweller","Silver","White",12000,20,14.3,false,true,"Simple","None",0,"PCJ","India",1,true,"Round","Daily","Unisex","Matte",29);

Necklace l25 = new Necklace("CaratLane","Gold","Yellow",46500,24,20.9,true,false,"Floral","Diamond",13,"CaratLane","India",2,true,"Round","Festival","Women","Glossy",21);
}
}