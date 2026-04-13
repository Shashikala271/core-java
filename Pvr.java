class Pvr{

int pvrId;
Screen screen = new Screen();

Pvr(){

}

Pvr(int pvrId, Screen screen){
this.pvrId=pvrId;
this.screen=screen;

}

public boolean saveScreen(int pvrId, Screen screen){

boolean isScreenSaved=false;
boolean isScreenIdValid=false;
boolean isScreenNamevalid=false;
boolean isScreenTimeValid=false;
this.screen=screen;
if(screen.screenId>0){
isScreenIdValid=true;
}

if(screen.screenName!=null&&!screen.screenName.isEmpty()){
isScreenNamevalid=true;

}

if(screen.screenTime!=null&&screen.screenTime.isEmpty()){
isScreenTimeValid=true;
}
isScreenSaved=true;

return isScreenSaved;

}


public void getDetails(){

System.out.println("Enter the screen id : "+this.screen.screenId);
System.out.println("Screen name : "+this.screen.screenName);
System.out.println("Screen time : "+this.screen.screenTime);

}
}