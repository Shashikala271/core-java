class Netflix{


String webSeries[]= new String[18];
int index;

public boolean addWebSeries(String webSeriess){
boolean isWebSeriesAdded =false;
if(webSeriess!=null&& !webSeriess.isEmpty()){
webSeries[index]=webSeriess;
index++;
isWebSeriesAdded=true;
}else{
System.out.println("Provide the valid webSeries name!!!!");
}

return isWebSeriesAdded;
}

public void getWebSeries(){ 

for(String webSeries:webSeries) {

System.out.println("Web series: "+webSeries);
}


}

}