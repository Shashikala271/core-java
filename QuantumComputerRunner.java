class QuantumComputerRunner{

public static void main(String[] args){

QuantumComputer q1 = new QuantumComputer("IBM-Q","IBM","Superconducting","Cryogenic","USA");

System.out.println("Name: " + q1.name);
System.out.println("Company: " + q1.company);
System.out.println("Qubit Type: " + q1.qubitType);
System.out.println("Cooling System: " + q1.coolingSystem);
System.out.println("Location: " + q1.location);

QuantumComputer q2 = new QuantumComputer(127,4,3);

System.out.println("Qubits: " + q2.qubits);
System.out.println("Processors: " + q2.processors);
System.out.println("Warranty: " + q2.warranty);

QuantumComputer q3 = new QuantumComputer(15000000,-273);

System.out.println("Price: " + q3.price);
System.out.println("Temperature: " + q3.temperature);

QuantumComputer q4 = new QuantumComputer(true,true);

System.out.println("Superconducting: " + q4.superconducting);
System.out.println("Cloud Access: " + q4.cloudAccess);

}
}