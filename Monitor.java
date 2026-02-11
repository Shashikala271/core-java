class Monitor{
static boolean isConnected;
static boolean turnedOnOrOff(){
if(isConnected==true){
isConnected=false;
System.out.println("The monitor is turned on!");
}else{
System.out.println("The monitoris turned off!");
}
return isConnected;
}
}