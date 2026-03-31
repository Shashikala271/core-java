class ApplicationInfo{ // encapsulated  class = privated data members, setter and getter methods, and 1 default constructor

private int appId;
private String appName;
private String version;
private String updatedOn;
private  String releasedOn;
private String  requiredOs;
private String  downloads;
private String  appPurchase;

public void  setAppId(int appId){
System.out.println("Setter method invoked...");
this.appId=appId;

}
public int getAppId(){
System.out.println("Getter method invoked..");
return this.appId;
}

public void setAppName(String appName){
System.out.println("Setter method invoked...");
this.appName=appName;
}

public String getAppName(){
System.out.println("Getter method invoked..");
return this.appName;

}

public void setVersion(String version){
System.out.println("Setter method invoked...");
this.version=version;

}

public String getVersion(){
System.out.println("Getter method invoked..");
return this.version;
}


public void setUpdatedOn(String updatedOn){
	this.updatedOn=updatedOn;
}

public String getUpdatedOn(){
	return this.updatedOn;
}


public void setReleasedOn(String releasedOn){
	this.releasedOn=releasedOn;
}
public String getReleasedOn(){
	return this.releasedOn;
}

public void setDownloads(String downloads){
	this.downloads=downloads;
}
public String getDownloads(){
	return this.downloads;
	
}
public void setAppPurchase(String appPurchase){
	this.appPurchase=appPurchase;
	
}
public String getAppPurchase(){
	return this.appPurchase;
}


}