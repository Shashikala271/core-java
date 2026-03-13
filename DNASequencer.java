class DNASequencer{

String brand;
String model;
String technology;
String labType;
String country;
int readLength;
int throughput;
int warranty;
double price;
double weight;
boolean portable;
boolean aiEnabled;

DNASequencer(String brand,String model,String technology,String labType,String country){
this.brand=brand;
this.model=model;
this.technology=technology;
this.labType=labType;
this.country=country;
}

DNASequencer(int readLength,int throughput,int warranty){
this.readLength=readLength;
this.throughput=throughput;
this.warranty=warranty;
}

DNASequencer(double price,double weight){
this.price=price;
this.weight=weight;
}

DNASequencer(boolean portable,boolean aiEnabled){
this.portable=portable;
this.aiEnabled=aiEnabled;
}

}