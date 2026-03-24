class Government {

    String competitiveExamNames[] = new String[9];
    int index;

    public boolean addCompetitiveExamName(String examName){

        boolean isExamAdded = false;

        if(examName != null && !examName.isEmpty()){
            competitiveExamNames[index] = examName;
            index++;
            isExamAdded = true;
        } else {
            System.out.println("Provide valid examName!!");
        }

        return isExamAdded;
    }

    public void getCompetitiveExamNameDetails(){

        for(String examName : competitiveExamNames){
            System.out.println("Competitive exam names are : " + examName);
        }
    }
}