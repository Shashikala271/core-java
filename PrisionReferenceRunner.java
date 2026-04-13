class PrisionReferenceRunner{

public static void main(String[] info){

Prision prision = new Prision();

Criminal criminal= new Criminal();

prision.criminal=criminal;

criminal.criminalId=55;
criminal.criminalName="Ram";
criminal.criminalLocation="RR nagar";

prision.getDetails();
}

}