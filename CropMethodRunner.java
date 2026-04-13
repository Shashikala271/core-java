class CropMethodRunner{

public  static  void main(String[] cropinfo){



Season season = new Season();
Crop crop =new Crop();

crop.saveSeason(66,season);

season.seasonId=44;
season.seasonName="Winter";
season.location="Dvg";

crop.getDetails();

}


}