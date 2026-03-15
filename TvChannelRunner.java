class TvChannelRunner {

    public static void main(String[] tinfo) {

        Tv tv = new Tv();

        tv.tvId = 1;
        tv.brandName = "Samsung";
        tv.modelName = "Crystal UHD";
        tv.screenSize = 55;
        tv.displayType = "LED";
        tv.resolution = "4K";
        tv.isSmartTv = true;
        tv.hasWifi = true;
        tv.hasBluetooth = true;
        tv.numberOfHdmiPorts = 3;
        tv.numberOfUsbPorts = 2;
        tv.operatingSystem = "Tizen";
        tv.price = 65000;
        tv.warrantyYears = 2;
        tv.color = "Black";
        tv.soundSystem = "Dolby Audio";
        tv.hasVoiceControl = true;
        tv.manufacturerCountry = "South Korea";
        tv.releaseYear = 2024;
        tv.energyRating = "5 Star";

        


        Channel channel = new Channel();
        tv.channel=channel;
        channel.channelId = 101;
        channel.channelName = "Star Sports";
        channel.channelType = "Sports";
        channel.language = "English";
        channel.country = "India";
        channel.launchYear = 1991;
        channel.ownerCompany = "Disney Star";
        channel.headquarters = "Mumbai";
        channel.isHdChannel = true;
        channel.isFreeChannel = false;
        channel.isPaidChannel = true;
        channel.channelNumber = 201;
        channel.broadcastArea = "Asia";
        channel.famousProgram = "IPL Live";
        channel.programType = "Sports Broadcasting";
        channel.contactEmail = "support@starsports.com";
        channel.website = "www.starsports.com";
        channel.totalShows = 50;
        channel.channelTagline = "Believe";
        channel.channelStatus = "Active";

        tv.getTvDetails();
    }
}