class TelevisionRunner {

    public static void main(String[] en){

        Television tv = new Television();

        tv.addChannelName("Star Sports");
        tv.addChannelName("Sony TV");
        tv.addChannelName("Zee TV");
        tv.addChannelName("Colors TV");
        tv.addChannelName("Sun TV");
        tv.addChannelName("Discovery Channel");
        tv.addChannelName("National Geographic");
        tv.addChannelName("History TV18");
        tv.addChannelName("MTV");
        tv.addChannelName("VH1");
        tv.addChannelName("CNN");
        tv.addChannelName("BBC News");
        tv.addChannelName("NDTV");
        tv.addChannelName("Aaj Tak");
        tv.addChannelName("Cartoon Network");
        tv.addChannelName("Disney Channel");
        tv.addChannelName("Nickelodeon");

        tv.getChannelNameDetails();
    }
}