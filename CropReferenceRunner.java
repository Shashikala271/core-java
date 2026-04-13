class CropReferenceRunner{

public  static  void main(String[] cropinfo){

Crop crop =new Crop();

Season season = new Season();

crop.season=season;

season.seasonId=44;
season.seasonName="Winter";
season.location="Dvg";

crop.getDetails();

}


}