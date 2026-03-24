class ElectricalShop {

    String appliances[] = new String[20];
    int index;

    public boolean addAppliance(String appliance){

        boolean isApplianceAdded = false;

        if(appliance != null && !appliance.isEmpty()){
            appliances[index] = appliance;
            index++;
            isApplianceAdded = true;
        } else {
            System.out.println("Provide valid appliance!!");
        }

        return isApplianceAdded;
    }

    public void getApplianceDetails(){

        for(String appliance : appliances){
            System.out.println("Appliances are : " + appliance);
        }
    }
}