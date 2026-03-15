class Stock {

    int stockId;
    String stockName;
    String companyName;
    String stockSymbol;
    String stockExchange;
    double currentPrice;
    double openingPrice;
    double closingPrice;
    double dayHigh;
    double dayLow;
    long marketCap;
    String sector;
    String industry;
    double dividendYield;
    double peRatio;
    boolean isBlueChip;
    boolean isActive;
    int totalShares;
    String listingDate;
    String stockStatus;

    public void getStockDetails(){

        System.out.println("-------");
        System.out.println("The Stock details : ");
        System.out.println("The stockName : "+this.stockName);
        System.out.println("The companyName : "+this.companyName);
        System.out.println("The stockSymbol : "+this.stockSymbol);
        System.out.println("The stockExchange : "+this.stockExchange);
        System.out.println("The currentPrice : "+this.currentPrice);
        System.out.println("The openingPrice : "+this.openingPrice);
        System.out.println("The closingPrice : "+this.closingPrice);
        System.out.println("The dayHigh : "+this.dayHigh);
        System.out.println("The dayLow : "+this.dayLow);
        System.out.println("The marketCap : "+this.marketCap);
        System.out.println("The sector : "+this.sector);
        System.out.println("The industry : "+this.industry);
        System.out.println("The dividendYield : "+this.dividendYield);
        System.out.println("The peRatio : "+this.peRatio);
        System.out.println("The isBlueChip : "+this.isBlueChip);
        System.out.println("The isActive : "+this.isActive);
        System.out.println("The totalShares : "+this.totalShares);
        System.out.println("The listingDate : "+this.listingDate);
        System.out.println("The stockStatus : "+this.stockStatus);
    }
}