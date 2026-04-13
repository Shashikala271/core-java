class Crop{

int cropId;
Season season= new Season();

Crop(){
}
Crop(int cropId, Season season){
this.cropId=cropId;
this.season=season;

}
public boolean saveSeason(int cropId,Season season){
boolean isSeasonSaved=false;
boolean isSeasonIdValid=false;
boolean isSeasonNameValid=false;
boolean isSeasonLocationValid=false;


this. season=season;
if(season.seasonId>0){
isSeasonIdValid=true;

}
if(season.seasonName!=null&&!season.seasonName.isEmpty()){
isSeasonNameValid=true;
}
if(season.location!=null&&!season.location.isEmpty()){
isSeasonLocationValid=true;
}
isSeasonSaved=true;
return isSeasonSaved;

}


public void getDetails(){

System.out.println("Season Id :"+this.season.seasonId);
System.out.println("Season name : "+this.season.seasonName);
System.out.println("Location: "+this.season.location);

}

}