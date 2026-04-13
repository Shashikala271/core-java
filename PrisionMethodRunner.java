class PrisionMethodRunner{

public static void main(String[] info){


Criminal criminal= new Criminal();
Prision prision = new Prision();
prision.saveCriminal(45,criminal);

criminal.criminalId=55;
criminal.criminalName="Ram";
criminal.criminalLocation="RR nagar";

prision.getDetails();
}

}