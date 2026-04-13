class Traffic{

Cop cop=new Cop();
int trafficId;

Traffic(){
}

Traffic(int trafficId,Cop cop){
this.cop=cop;
this.trafficId=trafficId;

}

public boolean saveCop(int trafficId,Cop cop){

boolean isCopSaved=false;
boolean isCopNameValid=false;
boolean isCopIdValid=false;
boolean isCopAreaValid=false;

this.cop=cop;

if(cop.copId>0){
isCopIdValid=true;
}
if(cop.copName!=null&&!cop.copName.isEmpty()){
isCopNameValid=true;

}
if(cop.copArea!=null&&!cop.copArea.isEmpty()){
isCopAreaValid=true;
}


isCopSaved=true;

return isCopSaved;
}

public void getDetails(){

System.out.println("Cop Id :"+this.cop.copId);
System.out.println("Cop Name : "+this.cop.copName);
System.out.println("Cop Area : "+this.cop.copArea);

}

}