class CropConstructorRunner{

public  static  void main(String[] cropinfo){



Season season = new Season();
Crop crop =new Crop(33, season);



season.seasonId=44;
season.seasonName="Winter";
season.location="Dvg";

crop.getDetails();

}


}