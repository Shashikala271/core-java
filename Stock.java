class Stock {

    int stockId;
    String stockName;
    String companyName;
    String sector;
    double currentPrice;
    double openPrice;
    double closePrice;
    double dayHigh;
    double dayLow;
    long marketCap;
    int volume;
    boolean isBlueChip;
    boolean isDividendPaying;
    boolean isHighRisk;
    String exchangeName;
    String stockSymbol;
    int listedYear;
    String headquarters;
    String ceoName;
    String stockStatus;

    public Stock(int stockId,String stockName,String companyName,String sector,
    double currentPrice,double openPrice,double closePrice,double dayHigh,
    double dayLow,long marketCap,int volume,boolean isBlueChip,
    boolean isDividendPaying,boolean isHighRisk,String exchangeName,
    String stockSymbol,int listedYear,String headquarters,
    String ceoName,String stockStatus){

        this.stockId=stockId;
        this.stockName=stockName;
        this.companyName=companyName;
        this.sector=sector;
        this.currentPrice=currentPrice;
        this.openPrice=openPrice;
        this.closePrice=closePrice;
        this.dayHigh=dayHigh;
        this.dayLow=dayLow;
        this.marketCap=marketCap;
        this.volume=volume;
        this.isBlueChip=isBlueChip;
        this.isDividendPaying=isDividendPaying;
        this.isHighRisk=isHighRisk;
        this.exchangeName=exchangeName;
        this.stockSymbol=stockSymbol;
        this.listedYear=listedYear;
        this.headquarters=headquarters;
        this.ceoName=ceoName;
        this.stockStatus=stockStatus;
    }

    public void getStockDetails(){

        System.out.println("------");
        System.out.println("Stock Details");
        System.out.println("stockId : "+this.stockId);
        System.out.println("stockName : "+this.stockName);
        System.out.println("companyName : "+this.companyName);
        System.out.println("sector : "+this.sector);
        System.out.println("currentPrice : "+this.currentPrice);
        System.out.println("openPrice : "+this.openPrice);
        System.out.println("closePrice : "+this.closePrice);
        System.out.println("dayHigh : "+this.dayHigh);
        System.out.println("dayLow : "+this.dayLow);
        System.out.println("marketCap : "+this.marketCap);
        System.out.println("volume : "+this.volume);
        System.out.println("isBlueChip : "+this.isBlueChip);
        System.out.println("isDividendPaying : "+this.isDividendPaying);
        System.out.println("isHighRisk : "+this.isHighRisk);
        System.out.println("exchangeName : "+this.exchangeName);
        System.out.println("stockSymbol : "+this.stockSymbol);
        System.out.println("listedYear : "+this.listedYear);
        System.out.println("headquarters : "+this.headquarters);
        System.out.println("ceoName : "+this.ceoName);
        System.out.println("stockStatus : "+this.stockStatus);
    }
}