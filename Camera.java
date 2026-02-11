class Camera{
static boolean isConnected;

static boolean connectionStatus(){

if(isConnected==true){
isConnected=false;
System.out.println("The camera is turned on!!");
}else{
System.out.println("The camera is turned off!!");
}
return isConnected;

}

}