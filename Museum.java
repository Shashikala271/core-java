class Museum {

    String historicalMonuments[] = new String[16];
    int index;

    public boolean addHistoricalMonument(String historicalMonument){

        boolean isMonumentAdded = false;

        if(historicalMonument != null && !historicalMonument.isEmpty()){
            historicalMonuments[index] = historicalMonument;
            index++;
            isMonumentAdded = true;
        } else {
            System.out.println("Provide valid historicalMonument!!");
        }

        return isMonumentAdded;
    }

    public void getHistoricalMonumentDetails(){

        for(String historicalMonument : historicalMonuments){
            System.out.println("Historical monuments are : " + historicalMonument);
        }
    }
}