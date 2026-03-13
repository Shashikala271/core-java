class QuantumComputer{

String name;
String company;
String qubitType;
String coolingSystem;
String location;
int qubits;
int processors;
int warranty;
double price;
double temperature;
boolean superconducting;
boolean cloudAccess;

QuantumComputer(String name,String company,String qubitType,String coolingSystem,String location){
this.name=name;
this.company=company;
this.qubitType=qubitType;
this.coolingSystem=coolingSystem;
this.location=location;
}

QuantumComputer(int qubits,int processors,int warranty){
this.qubits=qubits;
this.processors=processors;
this.warranty=warranty;
}

QuantumComputer(double price,double temperature){
this.price=price;
this.temperature=temperature;
}

QuantumComputer(boolean superconducting,boolean cloudAccess){
this.superconducting=superconducting;
this.cloudAccess=cloudAccess;
}

}