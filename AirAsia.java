class AirAsia {

    String passengers[] = new String[30];
    int index;

    public boolean addPassenger(String passenger){

        boolean isPassengerAdded = false;

        if(passenger != null && !passenger.isEmpty()){
            passengers[index] = passenger;
            index++;
            isPassengerAdded = true;
        } else {
            System.out.println("Provide valid passenger name!!");
        }

        return isPassengerAdded;
    }

    public void getPassengerDetails(){

        for(String passenger : passengers){
            System.out.println("Passengers are : " + passenger);
        }
    }
}