class Train {

    int trainId;
    String trainName;
    String source;
    String destination;
    String trainType;
    int totalBogie;
    int totalSeats;
    int speed;
    int totalStaff;
    String departureTime;
    String arrivalTime;
    boolean hasPantry;
    boolean hasSleeper;
    boolean hasAC;
    boolean hasWifi;
    String operatorName;
    int establishedYear;
    String contactNumber;
    double ticketRevenue;
    String status;

    Bogie bogie;

    public Train(int trainId,String trainName,String source,String destination,
    String trainType,int totalBogie,int totalSeats,int speed,int totalStaff,
    String departureTime,String arrivalTime,boolean hasPantry,boolean hasSleeper,
    boolean hasAC,boolean hasWifi,String operatorName,int establishedYear,
    String contactNumber,double ticketRevenue,String status,Bogie bogie){

        this.trainId=trainId;
        this.trainName=trainName;
        this.source=source;
        this.destination=destination;
        this.trainType=trainType;
        this.totalBogie=totalBogie;
        this.totalSeats=totalSeats;
        this.speed=speed;
        this.totalStaff=totalStaff;
        this.departureTime=departureTime;
        this.arrivalTime=arrivalTime;
        this.hasPantry=hasPantry;
        this.hasSleeper=hasSleeper;
        this.hasAC=hasAC;
        this.hasWifi=hasWifi;
        this.operatorName=operatorName;
        this.establishedYear=establishedYear;
        this.contactNumber=contactNumber;
        this.ticketRevenue=ticketRevenue;
        this.status=status;
        this.bogie=bogie;
    }

    public void getTrainDetails(){

        System.out.println("-------");
        System.out.println("Train Details");
        System.out.println("trainId : "+this.trainId);
        System.out.println("trainName : "+this.trainName);
        System.out.println("source : "+this.source);
        System.out.println("destination : "+this.destination);
        System.out.println("trainType : "+this.trainType);
        System.out.println("totalBogie : "+this.totalBogie);
        System.out.println("totalSeats : "+this.totalSeats);
        System.out.println("speed : "+this.speed);
        System.out.println("totalStaff : "+this.totalStaff);
        System.out.println("departureTime : "+this.departureTime);
        System.out.println("arrivalTime : "+this.arrivalTime);
        System.out.println("hasPantry : "+this.hasPantry);
        System.out.println("hasSleeper : "+this.hasSleeper);
        System.out.println("hasAC : "+this.hasAC);
        System.out.println("hasWifi : "+this.hasWifi);
        System.out.println("operatorName : "+this.operatorName);
        System.out.println("establishedYear : "+this.establishedYear);
        System.out.println("contactNumber : "+this.contactNumber);
        System.out.println("ticketRevenue : "+this.ticketRevenue);
        System.out.println("status : "+this.status);

        bogie.getBogieDetails();
    }
}