class GrowwStockRunner {

    public static void main(String[] gore) {

        Groww groww = new Groww();

        groww.growwId = 1;
        groww.appName = "Groww";
        groww.companyName = "Groww Technologies";
        groww.founderName = "Lalit Keshre";
        groww.establishedYear = 2016;
        groww.headquarters = "Bangalore";
        groww.country = "India";
        groww.totalUsers = 50000000;
        groww.ceoName = "Lalit Keshre";
        groww.mainService = "Stock Investment";
        groww.supportsStocks = true;
        groww.supportsMutualFunds = true;
        groww.supportsETFs = true;
        groww.supportsUSStocks = true;
        groww.mobilePlatform = "Android & iOS";
        groww.website = "www.groww.in";
        groww.contactEmail = "support@groww.in";
        groww.annualRevenue = 1000000000;
        groww.totalEmployees = 1200;
        groww.companyStatus = "Active";

        


        Stock stock = new Stock();
        groww.stock=stock;
        stock.stockId = 101;
        stock.stockName = "Infosys";
        stock.companyName = "Infosys Ltd";
        stock.stockSymbol = "INFY";
        stock.stockExchange = "NSE";
        stock.currentPrice = 1600;
        stock.openingPrice = 1580;
        stock.closingPrice = 1595;
        stock.dayHigh = 1610;
        stock.dayLow = 1575;
        stock.marketCap = 650000000000L;
        stock.sector = "IT";
        stock.industry = "Software Services";
        stock.dividendYield = 2.5;
        stock.peRatio = 28.5;
        stock.isBlueChip = true;
        stock.isActive = true;
        stock.totalShares = 420000000;
        stock.listingDate = "1993";
        stock.stockStatus = "Listed";

        groww.getGrowwDetails();
    }
}