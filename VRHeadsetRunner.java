class VRHeadsetRunner{

public static void main(String[] args){

VRHeadset v1 = new VRHeadset("Meta","Quest3","White","LCD","PC");

System.out.println("Brand: "+v1.brand);
System.out.println("Model: "+v1.model);
System.out.println("Color: "+v1.color);
System.out.println("Display Type: "+v1.displayType);
System.out.println("Compatibility: "+v1.compatibility);

VRHeadset v2 = new VRHeadset(2160,120,1);

System.out.println("Resolution: "+v2.resolution);
System.out.println("Refresh Rate: "+v2.refreshRate);
System.out.println("Warranty: "+v2.warranty);

VRHeadset v3 = new VRHeadset(45000,0.5);

System.out.println("Price: "+v3.price);
System.out.println("Weight: "+v3.weight);

VRHeadset v4 = new VRHeadset(true,true);

System.out.println("Hand Tracking: "+v4.handTracking);
System.out.println("Wireless: "+v4.wireless);

}
}