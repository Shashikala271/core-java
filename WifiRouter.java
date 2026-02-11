class WifiRouter{
static boolean isConnected;
static boolean connectionStatus(){
if(isConnected==false){
isConnected=true;
System.out.println("The WifiRouter is turned On");

}else{
System.out.println("The WifiRouter is turned off ");
}
return isConnected;
}


}