class Morchery{

int morcheryId;
DeadBody body= new DeadBody();

 Morchery(){}
 
 Morchery(int morcheryId, DeadBody body){
 this.morcheryId=morcheryId;
 this.body=body;
 
 }
 public boolean saveDeadBody(int morcheryId, DeadBody body){
 
 boolean isDeadBodySaved=false;
 boolean isDeadBodyIdValid=false;
 boolean isDeadBodyNameValid=false;
 boolean isDeadBodyLocationValid=false;
 
 this .body=body;
 
 if(body.deadBodyId>0){
 isDeadBodyIdValid=true;
 }
 if(body.deadBodyName!=null&&!body.deadBodyName.isEmpty()){
     isDeadBodyNameValid=true;
 }
 
 if(body.deadBodyLocation!=null&&!body.deadBodyLocation.isEmpty()){
 isDeadBodyLocationValid=true;
 }
 isDeadBodySaved=true;
 return isDeadBodySaved;
 }
public void getDetails(){

System.out.println("DeadBody id: "+this.body.deadBodyId);
System.out.println("DeadBody name: "+this.body.deadBodyName);
System.out.println("DeadBody location: "+this.body.deadBodyLocation);
}

}