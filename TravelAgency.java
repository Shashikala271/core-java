class TravelAgency {

    String places[] = new String[17];
    int index;

    public boolean addPlace(String place){

        boolean isPlaceAdded = false;

        if(place != null && !place.isEmpty()){
            places[index] = place;
            index++;
            isPlaceAdded = true;
        } else {
            System.out.println("Provide valid place!!");
        }

        return isPlaceAdded;
    }

    public void getPlaceDetails(){

        for(String place : places){
            System.out.println("Places are : " + place);
        }
    }
}