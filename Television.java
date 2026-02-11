class Television{

static boolean connectionStatus;

static boolean switchStatus(){

if(connectionStatus==false){
   connectionStatus=true;
   System.out.println("The Television is turned on!!");

}else{
   connectionStatus=false;
   System.out.println("The Television is turned off!!");
}

return connectionStatus;
}
}