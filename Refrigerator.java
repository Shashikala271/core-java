class Refrigerator{
 static boolean isConnected;
 
  static boolean onOrOff(){
 
 if(isConnected==true){
 isConnected=false;
 System.out.println("The Refrigerator is On!!");
 }else{
 System.out.println("The Refrigerator is Off!!");
 }
 
 return isConnected;
 }


}