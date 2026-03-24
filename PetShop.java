class PetShop {

    String petAccessories[] = new String[20];
    int index;

    public boolean addPetAccessory(String petAccessory){

        boolean isAccessoryAdded = false;

        if(petAccessory != null && !petAccessory.isEmpty()){
            petAccessories[index] = petAccessory;
            index++;
            isAccessoryAdded = true;
        } else {
            System.out.println("Provide valid petAccessory!!");
        }

        return isAccessoryAdded;
    }

    public void getPetAccessoryDetails(){

        for(String petAccessory : petAccessories){
            System.out.println("Pet accessories are : " + petAccessory);
        }
    }
}