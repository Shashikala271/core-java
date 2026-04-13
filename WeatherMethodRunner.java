class WeatherMethodRunner{

public static void main(String[] info){

Climate climate= new Climate();

Weather weather = new Weather();

weather.saveClimate(32,climate);
climate.climateId=34;
climate.climateLocation="DVG";
climate.temp="45C";

weather.getDetails();
}

}