class CricketRunner {

    public static void main(String[] args) {

        System.out.println("===== Default Constructor Objects =====");

        Cricket c1 = new Cricket(); 
		c1.teamName="India"; c1.captain="Rohit"; c1.players=11; c1.stadium="Chinnaswamy"; c1.overs=50; c1.wickets=10; c1.runs=320; c1.coach="Dravid"; c1.country="India"; c1.ranking=1; c1.worldCupWinner=true; c1.sponsor="Byjus"; c1.jerseyColor="Blue"; c1.matchesPlayed=1000; c1.matchesWon=600; c1.matchesLost=350; c1.matchesDraw=50; c1.bestPlayer="Kohli"; c1.totalTrophies=5; c1.boardName="BCCI";

        Cricket c2 = new Cricket(); 
		c2.teamName="Australia"; c2.captain="Cummins"; c2.players=11; c2.stadium="MCG"; c2.overs=50; c2.wickets=10; c2.runs=300; c2.coach="Andrew"; c2.country="Australia"; c2.ranking=2; c2.worldCupWinner=true; c2.sponsor="Qantas"; c2.jerseyColor="Yellow"; c2.matchesPlayed=950; c2.matchesWon=650; c2.matchesLost=250; c2.matchesDraw=50; c2.bestPlayer="Smith"; c2.totalTrophies=6; c2.boardName="CA";

        Cricket c3 = new Cricket(); 
		c3.teamName="England"; c3.captain="Buttler"; c3.players=11; c3.stadium="Lords"; c3.overs=50; c3.wickets=10; c3.runs=310; c3.coach="Matthew"; c3.country="England"; c3.ranking=3; c3.worldCupWinner=true; c3.sponsor="NatWest"; c3.jerseyColor="Red"; c3.matchesPlayed=900; c3.matchesWon=500; c3.matchesLost=350; c3.matchesDraw=50; c3.bestPlayer="Root"; c3.totalTrophies=2; c3.boardName="ECB";

        Cricket c4 = new Cricket(); 
		c4.teamName="Pakistan"; c4.captain="Babar"; c4.players=11; c4.stadium="Karachi"; c4.overs=50; c4.wickets=10; c4.runs=290; c4.coach="Saqlain"; c4.country="Pakistan"; c4.ranking=4; c4.worldCupWinner=true; c4.sponsor="Pepsi"; c4.jerseyColor="Green"; c4.matchesPlayed=850; c4.matchesWon=480; c4.matchesLost=320; c4.matchesDraw=50; c4.bestPlayer="Babar"; c4.totalTrophies=1; c4.boardName="PCB";

        Cricket c5 = new Cricket(); 
		c5.teamName="SA"; c5.captain="Markram"; c5.players=11; c5.stadium="CapeTown"; c5.overs=50; c5.wickets=10; c5.runs=275; c5.coach="Boucher"; c5.country="SA"; c5.ranking=5; c5.worldCupWinner=false; c5.sponsor="StandardBank"; c5.jerseyColor="Green"; c5.matchesPlayed=800; c5.matchesWon=420; c5.matchesLost=330; c5.matchesDraw=50; c5.bestPlayer="ABD"; c5.totalTrophies=0; c5.boardName="CSA";
		
Cricket c6 = new Cricket(); 
c6.teamName="NewZealand"; c6.captain="Williamson"; c6.players=11; c6.stadium="Auckland"; c6.overs=50; c6.wickets=10; c6.runs=285; c6.coach="Gary"; c6.country="NZ"; c6.ranking=6; c6.worldCupWinner=false; c6.sponsor="ANZ"; c6.jerseyColor="Black"; c6.matchesPlayed=780; c6.matchesWon=400; c6.matchesLost=330; c6.matchesDraw=50; c6.bestPlayer="Williamson"; c6.totalTrophies=0; c6.boardName="NZC";

Cricket c7 = new Cricket(); 
c7.teamName="SriLanka"; c7.captain="Shanaka"; c7.players=11; c7.stadium="Colombo"; c7.overs=50; c7.wickets=10; c7.runs=270; c7.coach="Silverwood"; c7.country="SriLanka"; c7.ranking=7; c7.worldCupWinner=true; c7.sponsor="Dialog"; c7.jerseyColor="Blue"; c7.matchesPlayed=750; c7.matchesWon=390; c7.matchesLost=310; c7.matchesDraw=50; c7.bestPlayer="Muralitharan"; c7.totalTrophies=1; c7.boardName="SLC";

Cricket c8 = new Cricket(); 
c8.teamName="Bangladesh"; c8.captain="Shakib"; c8.players=11; c8.stadium="Dhaka"; c8.overs=50; c8.wickets=10; c8.runs=265; c8.coach="Hathurusingha"; c8.country="Bangladesh"; c8.ranking=8; c8.worldCupWinner=false; c8.sponsor="Robi"; c8.jerseyColor="Green"; c8.matchesPlayed=700; c8.matchesWon=320; c8.matchesLost=330; c8.matchesDraw=50; c8.bestPlayer="Shakib"; c8.totalTrophies=0; c8.boardName="BCB";

Cricket c9 = new Cricket(); 
c9.teamName="WestIndies"; c9.captain="Holder"; c9.players=11; c9.stadium="Barbados"; c9.overs=50; c9.wickets=10; c9.runs=280; c9.coach="Simmons"; c9.country="WI"; c9.ranking=9; c9.worldCupWinner=true; c9.sponsor="Digicel"; c9.jerseyColor="Maroon"; c9.matchesPlayed=720; c9.matchesWon=340; c9.matchesLost=330; c9.matchesDraw=50; c9.bestPlayer="Lara"; c9.totalTrophies=2; c9.boardName="WICB";

Cricket c10 = new Cricket(); 
c10.teamName="Afghanistan"; c10.captain="Rashid"; c10.players=11; c10.stadium="Kabul"; c10.overs=50; c10.wickets=10; c10.runs=250; c10.coach="Trott"; c10.country="Afghanistan"; c10.ranking=10; c10.worldCupWinner=false; c10.sponsor="Alokozay"; c10.jerseyColor="Blue"; c10.matchesPlayed=500; c10.matchesWon=200; c10.matchesLost=250; c10.matchesDraw=50; c10.bestPlayer="Rashid"; c10.totalTrophies=0; c10.boardName="ACB";

Cricket c11 = new Cricket(); 
c11.teamName="Ireland"; c11.captain="Balbirnie"; c11.players=11; c11.stadium="Dublin"; c11.overs=50; c11.wickets=10; c11.runs=240; c11.coach="White"; c11.country="Ireland"; c11.ranking=11; c11.worldCupWinner=false; c11.sponsor="Guinness"; c11.jerseyColor="Green"; c11.matchesPlayed=400; c11.matchesWon=180; c11.matchesLost=180; c11.matchesDraw=40; c11.bestPlayer="Stirling"; c11.totalTrophies=0; c11.boardName="CricketIreland";

Cricket c12 = new Cricket(); 
c12.teamName="Zimbabwe"; c12.captain="Ervine"; c12.players=11; c12.stadium="Harare"; c12.overs=50; c12.wickets=10; c12.runs=235; c12.coach="Houghton"; c12.country="Zimbabwe"; c12.ranking=12; c12.worldCupWinner=false; c12.sponsor="Castle"; c12.jerseyColor="Red"; c12.matchesPlayed=420; c12.matchesWon=160; c12.matchesLost=210; c12.matchesDraw=50; c12.bestPlayer="Flower"; c12.totalTrophies=0; c12.boardName="ZC";

Cricket c13 = new Cricket(); 
c13.teamName="Scotland"; c13.captain="Coetzer"; c13.players=11; c13.stadium="Edinburgh"; c13.overs=50; c13.wickets=10; c13.runs=230; c13.coach="Berger"; c13.country="Scotland"; c13.ranking=13; c13.worldCupWinner=false; c13.sponsor="Saltire"; c13.jerseyColor="Purple"; c13.matchesPlayed=300; c13.matchesWon=120; c13.matchesLost=150; c13.matchesDraw=30; c13.bestPlayer="Coetzer"; c13.totalTrophies=0; c13.boardName="CricketScotland";

Cricket c14 = new Cricket(); 
c14.teamName="Netherlands"; c14.captain="Edwards"; c14.players=11; c14.stadium="Amsterdam"; c14.overs=50; c14.wickets=10; c14.runs=225; c14.coach="Ryan"; c14.country="Netherlands"; c14.ranking=14; c14.worldCupWinner=false; c14.sponsor="Heineken"; c14.jerseyColor="Orange"; c14.matchesPlayed=280; c14.matchesWon=110; c14.matchesLost=140; c14.matchesDraw=30; c14.bestPlayer="TenDoeschate"; c14.totalTrophies=0; c14.boardName="KNCB";

Cricket c15 = new Cricket(); 
c15.teamName="Nepal"; c15.captain="RohitPaudel"; c15.players=11; c15.stadium="Kathmandu"; c15.overs=50; c15.wickets=10; c15.runs=220; c15.coach="Monty"; c15.country="Nepal"; c15.ranking=15; c15.worldCupWinner=false; c15.sponsor="Yeti"; c15.jerseyColor="Red"; c15.matchesPlayed=200; c15.matchesWon=90; c15.matchesLost=90; c15.matchesDraw=20; c15.bestPlayer="Sandeep"; c15.totalTrophies=0; c15.boardName="CAN";

Cricket c16 = new Cricket(); 
c16.teamName="UAE"; c16.captain="Rizwan"; c16.players=11; c16.stadium="Dubai"; c16.overs=50; c16.wickets=10; c16.runs=215; c16.coach="Robin"; c16.country="UAE"; c16.ranking=16; c16.worldCupWinner=false; c16.sponsor="Emirates"; c16.jerseyColor="Blue"; c16.matchesPlayed=180; c16.matchesWon=80; c16.matchesLost=80; c16.matchesDraw=20; c16.bestPlayer="Shaiman"; c16.totalTrophies=0; c16.boardName="ECB";

Cricket c17 = new Cricket(); 
c17.teamName="Oman"; c17.captain="Zeeshan"; c17.players=11; c17.stadium="Muscat"; c17.overs=50; c17.wickets=10; c17.runs=210; c17.coach="Duleep"; c17.country="Oman"; c17.ranking=17; c17.worldCupWinner=false; c17.sponsor="Ooredoo"; c17.jerseyColor="Red"; c17.matchesPlayed=150; c17.matchesWon=70; c17.matchesLost=60; c17.matchesDraw=20; c17.bestPlayer="Bilal"; c17.totalTrophies=0; c17.boardName="OCA";

Cricket c18 = new Cricket(); 
c18.teamName="USA"; c18.captain="Monank"; c18.players=11; c18.stadium="Texas"; c18.overs=50; c18.wickets=10; c18.runs=205; c18.coach="Pubudu"; c18.country="USA"; c18.ranking=18; c18.worldCupWinner=false; c18.sponsor="Nike"; c18.jerseyColor="Blue"; c18.matchesPlayed=140; c18.matchesWon=65; c18.matchesLost=55; c18.matchesDraw=20; c18.bestPlayer="AaronJones"; c18.totalTrophies=0; c18.boardName="USAC";

Cricket c19 = new Cricket(); 
c19.teamName="Canada"; c19.captain="Saad"; c19.players=11; c19.stadium="Toronto"; c19.overs=50; c19.wickets=10; c19.runs=200; c19.coach="Davison"; c19.country="Canada"; c19.ranking=19; c19.worldCupWinner=false; c19.sponsor="TimHortons"; c19.jerseyColor="Red"; c19.matchesPlayed=130; c19.matchesWon=60; c19.matchesLost=50; c19.matchesDraw=20; c19.bestPlayer="Kumar"; c19.totalTrophies=0; c19.boardName="CricketCanada";

Cricket c20 = new Cricket(); 
c20.teamName="Kenya"; c20.captain="Tikolo"; c20.players=11; c20.stadium="Nairobi"; c20.overs=50; c20.wickets=10; c20.runs=198; c20.coach="Odoyo"; c20.country="Kenya"; c20.ranking=20; c20.worldCupWinner=false; c20.sponsor="Safaricom"; c20.jerseyColor="Green"; c20.matchesPlayed=120; c20.matchesWon=55; c20.matchesLost=45; c20.matchesDraw=20; c20.bestPlayer="Odumbe"; c20.totalTrophies=0; c20.boardName="CK";

Cricket c21 = new Cricket(); 
c21.teamName="Japan"; c21.captain="Tanaka"; c21.players=11; c21.stadium="Tokyo"; c21.overs=50; c21.wickets=10; c21.runs=195; c21.coach="Sato"; c21.country="Japan"; c21.ranking=21; c21.worldCupWinner=false; c21.sponsor="Toyota"; c21.jerseyColor="White"; c21.matchesPlayed=110; c21.matchesWon=50; c21.matchesLost=40; c21.matchesDraw=20; c21.bestPlayer="Suzuki"; c21.totalTrophies=0; c21.boardName="JCA";

Cricket c22 = new Cricket(); 
c22.teamName="Germany"; c22.captain="Hans"; c22.players=11; c22.stadium="Berlin"; c22.overs=50; c22.wickets=10; c22.runs=190; c22.coach="Muller"; c22.country="Germany"; c22.ranking=22; c22.worldCupWinner=false; c22.sponsor="Adidas"; c22.jerseyColor="Black"; c22.matchesPlayed=100; c22.matchesWon=45; c22.matchesLost=35; c22.matchesDraw=20; c22.bestPlayer="Schmidt"; c22.totalTrophies=0; c22.boardName="GCB";

Cricket c23 = new Cricket(); 
c23.teamName="France"; c23.captain="Pierre"; c23.players=11; c23.stadium="Paris"; c23.overs=50; c23.wickets=10; c23.runs=188; c23.coach="Jean"; c23.country="France"; c23.ranking=23; c23.worldCupWinner=false; c23.sponsor="Renault"; c23.jerseyColor="Blue"; c23.matchesPlayed=95; c23.matchesWon=40; c23.matchesLost=35; c23.matchesDraw=20; c23.bestPlayer="Louis"; c23.totalTrophies=0; c23.boardName="FCF";

Cricket c24 = new Cricket(); 
c24.teamName="Italy"; c24.captain="Marco"; c24.players=11; c24.stadium="Rome"; c24.overs=50; c24.wickets=10; c24.runs=185; c24.coach="Giovanni"; c24.country="Italy"; c24.ranking=24; c24.worldCupWinner=false; c24.sponsor="Puma"; c24.jerseyColor="Blue"; c24.matchesPlayed=90; c24.matchesWon=38; c24.matchesLost=32; c24.matchesDraw=20; c24.bestPlayer="Luca"; c24.totalTrophies=0; c24.boardName="ICB";

Cricket c25 = new Cricket(); 
c25.teamName="Spain"; c25.captain="Carlos"; c25.players=11; c25.stadium="Madrid"; c25.overs=50; c25.wickets=10; c25.runs=182; c25.coach="Miguel"; c25.country="Spain"; c25.ranking=25; c25.worldCupWinner=false; c25.sponsor="Nike"; c25.jerseyColor="Red"; c25.matchesPlayed=85; c25.matchesWon=35; c25.matchesLost=30; c25.matchesDraw=20; c25.bestPlayer="Diego"; c25.totalTrophies=0; c25.boardName="SCB";
		
		
	System.out.println("----- Parameterized Constructor Objects -----");

        Cricket p1=new Cricket("India","Rohit",11,"Chinnaswamy",50,10,320,"Dravid","India",1,true,"Byjus","Blue",1000,600,350,50,"Kohli",5,"BCCI");
        Cricket p2=new Cricket("Australia","Cummins",11,"MCG",50,10,300,"Andrew","Australia",2,true,"Qantas","Yellow",950,650,250,50,"Smith",6,"CA");
        Cricket p3=new Cricket("England","Buttler",11,"Lords",50,10,310,"Matthew","England",3,true,"NatWest","Red",900,500,350,50,"Root",2,"ECB");
        Cricket p4=new Cricket("Pakistan","Babar",11,"Karachi",50,10,290,"Saqlain","Pakistan",4,true,"Pepsi","Green",850,480,320,50,"Babar",1,"PCB");
        Cricket p5=new Cricket("SouthAfrica","Markram",11,"CapeTown",50,10,275,"Boucher","SA",5,false,"StandardBank","Green",800,420,330,50,"ABD",0,"CSA");

        Cricket p6=new Cricket("India","Rohit",11,"Chinnaswamy",50,10,320,"Dravid","India",1,true,"Byjus","Blue",1000,600,350,50,"Kohli",5,"BCCI");
        Cricket p7=new Cricket("India","Rohit",11,"Wankhede",50,10,300,"Dravid","India",1,true,"Byjus","Blue",900,550,300,50,"Kohli",5,"BCCI");
        Cricket p8=new Cricket("India","Rohit",11,"EdenGardens",50,10,310,"Dravid","India",1,true,"Byjus","Blue",920,560,310,50,"Kohli",5,"BCCI");
        Cricket p9=new Cricket("India","Rohit",11,"Chepauk",50,10,305,"Dravid","India",1,true,"Byjus","Blue",910,555,305,50,"Kohli",5,"BCCI");
        Cricket p10=new Cricket("India","Rohit",11,"Kotla",50,10,315,"Dravid","India",1,true,"Byjus","Blue",930,565,315,50,"Kohli",5,"BCCI");

        Cricket p11=new Cricket("Australia","Cummins",11,"MCG",50,10,300,"Andrew","Australia",2,true,"Qantas","Yellow",950,650,250,50,"Smith",6,"CA");
        Cricket p12=new Cricket("Australia","Cummins",11,"SCG",50,10,295,"Andrew","Australia",2,true,"Qantas","Yellow",940,640,250,50,"Smith",6,"CA");
        Cricket p13=new Cricket("Australia","Cummins",11,"Gabba",50,10,310,"Andrew","Australia",2,true,"Qantas","Yellow",960,660,250,50,"Smith",6,"CA");
        Cricket p14=new Cricket("Australia","Cummins",11,"Adelaide",50,10,305,"Andrew","Australia",2,true,"Qantas","Yellow",955,655,250,50,"Smith",6,"CA");
        Cricket p15=new Cricket("Australia","Cummins",11,"Perth",50,10,298,"Andrew","Australia",2,true,"Qantas","Yellow",945,645,250,50,"Smith",6,"CA");

        Cricket p16=new Cricket("England","Buttler",11,"Lords",50,10,310,"Matthew","England",3,true,"NatWest","Red",900,500,350,50,"Root",2,"ECB");
        Cricket p17=new Cricket("England","Buttler",11,"Oval",50,10,300,"Matthew","England",3,true,"NatWest","Red",890,495,345,50,"Root",2,"ECB");
        Cricket p18=new Cricket("England","Buttler",11,"Headingley",50,10,305,"Matthew","England",3,true,"NatWest","Red",895,498,347,50,"Root",2,"ECB");
        Cricket p19=new Cricket("England","Buttler",11,"TrentBridge",50,10,299,"Matthew","England",3,true,"NatWest","Red",892,496,346,50,"Root",2,"ECB");
        Cricket p20=new Cricket("England","Buttler",11,"OldTrafford",50,10,315,"Matthew","England",3,true,"NatWest","Red",905,505,350,50,"Root",2,"ECB");

        Cricket p21=new Cricket("Pakistan","Babar",11,"Karachi",50,10,290,"Saqlain","Pakistan",4,true,"Pepsi","Green",850,480,320,50,"Babar",1,"PCB");
        Cricket p22=new Cricket("Pakistan","Babar",11,"Lahore",50,10,295,"Saqlain","Pakistan",4,true,"Pepsi","Green",855,485,320,50,"Babar",1,"PCB");
        Cricket p23=new Cricket("Pakistan","Babar",11,"Rawalpindi",50,10,300,"Saqlain","Pakistan",4,true,"Pepsi","Green",860,490,320,50,"Babar",1,"PCB");
        Cricket p24=new Cricket("Pakistan","Babar",11,"Multan",50,10,288,"Saqlain","Pakistan",4,true,"Pepsi","Green",845,475,320,50,"Babar",1,"PCB");
        Cricket p25=new Cricket("Pakistan","Babar",11,"Peshawar",50,10,292,"Saqlain","Pakistan",4,true,"Pepsi","Green",848,478,320,50,"Babar",1,"PCB");
	
		
	}
}
		