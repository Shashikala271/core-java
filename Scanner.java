class Scanner{
static boolean isConnected;
static boolean connectionStatus(){
if(isConnected==false){
isConnected=true;
System.out.println("The Scanner is turned on");

}else{
System.out.println("The Scanner is turned off");

}

return isConnected;
}


}