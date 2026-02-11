class Geyser{
static boolean turnedOnOrOff;
static boolean connectionStatus(){

if(turnedOnOrOff==false){
turnedOnOrOff=true;
System.out.println("The Geyser is turned on");
}else{
System.out.println("The Geyser is turned off");
}
return turnedOnOrOff;
}



}