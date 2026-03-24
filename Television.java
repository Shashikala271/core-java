class Television {

    String channelNames[] = new String[17];
    int index;

    public boolean addChannelName(String channelName){

        boolean isChannelAdded = false;

        if(channelName != null && !channelName.isEmpty()){
            channelNames[index] = channelName;
            index++;
            isChannelAdded = true;
        } else {
            System.out.println("Provide valid channelName!!");
        }

        return isChannelAdded;
    }

    public void getChannelNameDetails(){

        for(String channelName : channelNames){
            System.out.println("Channel names are : " + channelName);
        }
    }
}