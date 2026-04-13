class Weather{

int weatherId;

Climate climate = new Climate();

Weather(){
}
Weather(int weatherId, Climate climate){
this.weatherId=weatherId;
this.climate=climate;

}

public boolean saveClimate(int weatherId,Climate climate){

boolean isClimateSaved=false;
boolean isClimateIdValid=false;
boolean isClimateLocationValid=false;
boolean isTempValid=false;

this.climate=climate;

if(climate.climateId>0){
isClimateIdValid=true;
} 
if(climate.climateLocation!=null&&!climate.climateLocation.isEmpty()){
isClimateLocationValid=true;
}

if(climate.temp!=null&&!climate.temp.isEmpty()){
isTempValid=true;


}
isClimateSaved=true;
return isClimateSaved;

}
public void getDetails(){


System.out.println("Climate Id : "+this.climate.climateId);
System.out.println("Climate Location : "+this.climate.climateLocation);
System.out.println("Temperature : "+this.climate.temp);

}
}
