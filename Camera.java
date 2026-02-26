class Camera{

static int resolution;
static String sensorSize;
static double aperture;
static double shutterSpeed;
static int isoSens;
static String focusMode;
static int opticalZoom;
static String whiteBalance;
static int frameRate;
static double dynamicRange;

static boolean createCamera(int resoln,String senSize,double apert,
double shutSpeed,int iso,String fMode,int optiZoom,String whiteBal,
int fRate,double dyRange){

boolean isCameraCreated=false;
boolean isResolutionValid=false;
boolean isSensorSizeValid=false;
boolean isApertureValid=false;
boolean isShutterSpeedValid=false;
boolean isIsoValid=false;
boolean isFocusModeValid=false;
boolean isOpticalZoomvalid=false;
boolean isWhiteBalanceValid=false;
boolean isFrameRateValid=false;
boolean isDynamicRangeValid=false;



if(resoln!=0){
System.out.println("Resolution validated successfully..");
resolution=resoln;
isResolutionValid=true;


}else{

System.out.println("Resolution is required...!!");
}
if(senSize!=null&&!senSize.isEmpty()){
System.out.println("Sensor Size validated successfully..");
sensorSize=senSize;
isSensorSizeValid=true;

}else{
System.out.println("Sensor Size is required..!!");
}
if(apert!=0.0){
System.out.println("Aperature validated successfully..");
aperture=apert;
isApertureValid=true;

}else{

System.out.println(" Aperature is required..");
}
if(shutSpeed!=0.0){
System.out.println("Shutter Speed validated successfully..");
shutterSpeed=shutSpeed;
isShutterSpeedValid=true;
}else{
System.out.println("Shutter Speed is required...");
}
if(iso!=0){
System.out.println("ISO validated successfully...");
isoSens=iso;
isIsoValid=true;
}else{
System.out.println("ISO is required...");
}
if(fMode!=null&&!fMode.isEmpty()){
System.out.println("Focus Mode Validated successfully...");
focusMode=fMode;
isFocusModeValid=true;
}else{
System.out.println("Focus Mode is required...");
}
if(optiZoom!=0){
System.out.println("Optical Zoom validated successfully...");
opticalZoom=optiZoom;
isOpticalZoomvalid=true;
}else{
System.out.println("Optical zoom is required...");
}
if(whiteBal!=null&&!whiteBal.isEmpty()){
System.out.println("White balance validated successfully...");
whiteBalance=whiteBal;
isWhiteBalanceValid=true;
}else{
System.out.println("white Balance is required...");
}
if(fRate!=0){
System.out.println("frameRate validated successfully..");
frameRate=fRate;
isFrameRateValid=true;
}else{
System.out.println("Frame rate is required...");
}
if(dyRange!=0.0){
System.out.println("dynamicRange validated successfully..");
dynamicRange=dyRange;
isDynamicRangeValid=true;
}else{
System.out.println("dynamicRange is required....");
}
if(isResolutionValid==true&&isSensorSizeValid==true&&isApertureValid==true&&isShutterSpeedValid==true&&isIsoValid==true&&isFocusModeValid==true&&isOpticalZoomvalid==true&&isWhiteBalanceValid==true&&isFrameRateValid==true&&isDynamicRangeValid==true){
isCameraCreated=true;
}

return isCameraCreated;
}
static void getCameraDetails(){

System.out.println("The camera details are : ");
System.out.println("camera resolution : "+resolution);
System.out.println("Camera sensorSize: "+sensorSize);
System.out.println("Camera aperture : "+aperture);
System.out.println("camera shutterSpeed :"+shutterSpeed);
System.out.println("camera ISO : "+isoSens);
System.out.println("camera Focus mode: "+focusMode);
System.out.println("Camera opticalZoom: "+opticalZoom);
System.out.println("Camera whiteBalance: "+whiteBalance);
System.out.println("Camera Frame rate: "+frameRate);
System.out.println("camera dynamicRange: "+dynamicRange);

}

}