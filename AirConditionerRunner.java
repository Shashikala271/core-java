class AirConditionerRunner{
public static void main(String[] airconditionerinfo){

AirConditioner air = new AirConditioner();
air.brand="Aqua";
air.model="modern";
air.price=2000.00;
air.type="Electronic";
air.weight=20.00;
air.color="Blue";
air.isWorking=true;
air.warranty=2;

System.out.println("Brand name of the brand is : "+air.brand);
System.out.println("AirConditioner model : "+air.model);
System.out.println("AirConditioner price: "+air.price);
System.out.println("AirConditioner type : "+air.type);
System.out.println("AirConditioner weight: "+air.weight);
System.out.println("AirConditioner color: "+air.color);
System.out.println("AirConditioner isWorking: "+air.isWorking);
System.out.println("AirConditioner warranty: "+air.warranty);

}

}