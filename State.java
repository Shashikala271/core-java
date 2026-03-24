class State {

    String highwayNames[] = new String[9];
    int index;

    public boolean addHighwayName(String highwayName){

        boolean isHighwayAdded = false;

        if(highwayName != null && !highwayName.isEmpty()){
            highwayNames[index] = highwayName;
            index++;
            isHighwayAdded = true;
        } else {
            System.out.println("Provide valid highwayName!!");
        }

        return isHighwayAdded;
    }

    public void getHighwayNameDetails(){

        for(String highwayName : highwayNames){
            System.out.println("Highway names are : " + highwayName);
        }
    }
}