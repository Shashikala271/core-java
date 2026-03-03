class MysoreSandalSoapRunner{

public static void main(String[] sandal){



MysoreSandalSoap sandalSoap=new MysoreSandalSoap();


sandalSoap.brand="MysoreSandalSoap";
sandalSoap.weightInGrams=4.56;
sandalSoap.price=60.00;
sandalSoap.fragrance="fruity";
sandalSoap.isOriginal=true;


System.out.println("The brand name is: "+sandalSoap.brand);
System.out.println("The weightInGrams : "+sandalSoap.weightInGrams);
System.out.println("The price is: "+sandalSoap.price);
System.out.println("The fragrance is: "+sandalSoap.fragrance);
System.out.println("Is original: "+sandalSoap.isOriginal);
}
}