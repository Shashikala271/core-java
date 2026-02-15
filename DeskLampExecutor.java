class DeskLampExecutor{
public static void main(String[] lamp){
String type=DeskLamp.finishType();
System.out.println(type);
String material=DeskLamp.baseMaterial();
System.out.println(material);
String bulb=DeskLamp.bulbBase();
System.out.println(bulb);
int weight=DeskLamp.itemWeight();
System.out.println(weight);
String switchs=DeskLamp.switchType();
System.out.println(switchs);
//String brandName‎=DeskLamp.brand‎();
//System.out.println(brand‎Name);
String colour=DeskLamp.colour();
System.out.println(colour);
String power=DeskLamp.powerSource();
System.out.println(power);
String shape=DeskLamp.shape();
System.out.println(shape);
boolean isWaterproof=DeskLamp.isWaterproof();
System.out.println(isWaterproof);

String certi=DeskLamp.certification();
System.out.println(certi);
String country=DeskLamp.countryOfOrigin();
System.out.println(country);
}
}