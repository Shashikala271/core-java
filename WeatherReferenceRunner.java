class WeatherReferenceRunner{

public static void main(String[] info){


Weather weather = new Weather();

Climate climate= new Climate();

weather.climate=climate;

climate.climateId=34;
climate.climateLocation="DVG";
climate.temp="45C";

weather.getDetails();
}

}