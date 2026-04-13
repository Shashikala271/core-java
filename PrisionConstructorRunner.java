class PrisionConstructorRunner{

public static void main(String[] info){


Criminal criminal= new Criminal();
Prision prision = new Prision(56,criminal);


criminal.criminalId=55;
criminal.criminalName="Ram";
criminal.criminalLocation="RR nagar";

prision.getDetails();
}

}