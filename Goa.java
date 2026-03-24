class Goa {

    String beachNames[] = new String[19];
    int index;

    public boolean addBeachName(String beachName){

        boolean isBeachAdded = false;

        if(beachName != null && !beachName.isEmpty()){
            beachNames[index] = beachName;
            index++;
            isBeachAdded = true;
        } else {
            System.out.println("Provide valid beachName!!");
        }

        return isBeachAdded;
    }

    public void getBeachNameDetails(){

        for(String beachName : beachNames){
            System.out.println("Beach names are : " + beachName);
        }
    }
}