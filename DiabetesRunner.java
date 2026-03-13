class DiabetesRunner {

    public static void main(String[] args) {

        Diabetes d1 = new Diabetes("Type1",120,"High",7.5,"Insulin",25,"Dr Rao",true,2023,"India");
        Diabetes d2 = new Diabetes("Type2",140,"Very High",8.2,"Metformin",45,"Dr Ravi",true,2024,"USA");
        Diabetes d3 = new Diabetes("Gestational",150,"High",7.8,"Diet Control",30,"Dr Kumar",false,2022,"UK");
        Diabetes d4 = new Diabetes("Type2",135,"Moderate",6.9,"Insulin",50,"Dr Mehta",true,2021,"Canada");
        Diabetes d5 = new Diabetes("Type1",160,"Very High",9.1,"Insulin",20,"Dr Shyam",true,2023,"India");
        Diabetes d6 = new Diabetes("Type2",145,"High",7.3,"Exercise",55,"Dr Vivek",false,2020,"Australia");
        Diabetes d7 = new Diabetes("Gestational",155,"High",8.0,"Diet",32,"Dr Arun",false,2022,"India");
        Diabetes d8 = new Diabetes("Type2",138,"Moderate",6.7,"Metformin",48,"Dr Raj",true,2021,"USA");
        Diabetes d9 = new Diabetes("Type1",170,"Very High",9.5,"Insulin",18,"Dr Dev",true,2024,"UK");
        Diabetes d10 = new Diabetes("Type2",142,"High",7.1,"Medicine",60,"Dr Ajay",true,2023,"India");

        d1.display();
        d2.display();
        d3.display();
        d4.display();
        d5.display();
        d6.display();
        d7.display();
        d8.display();
        d9.display();
        d10.display();
    }
}