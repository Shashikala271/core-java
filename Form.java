class Form {

    int formId;
    String formName;
    String originCountry;
    String originState;
    String styleType;
    int stepsCount;
    boolean classical;
    boolean folk;
    boolean modern;
    String costumeType;
    String musicType;
    int performers;
    String difficultyLevel;
    int durationMinutes;
    String famousPerformer;
    boolean stagePerformance;
    String rhythmType;
    String trainingLevel;
    String instrumentUsed;
    String formStatus;

    public Form(int formId,String formName,String originCountry,String originState,
    String styleType,int stepsCount,boolean classical,boolean folk,boolean modern,
    String costumeType,String musicType,int performers,String difficultyLevel,
    int durationMinutes,String famousPerformer,boolean stagePerformance,
    String rhythmType,String trainingLevel,String instrumentUsed,String formStatus){

        this.formId=formId;
        this.formName=formName;
        this.originCountry=originCountry;
        this.originState=originState;
        this.styleType=styleType;
        this.stepsCount=stepsCount;
        this.classical=classical;
        this.folk=folk;
        this.modern=modern;
        this.costumeType=costumeType;
        this.musicType=musicType;
        this.performers=performers;
        this.difficultyLevel=difficultyLevel;
        this.durationMinutes=durationMinutes;
        this.famousPerformer=famousPerformer;
        this.stagePerformance=stagePerformance;
        this.rhythmType=rhythmType;
        this.trainingLevel=trainingLevel;
        this.instrumentUsed=instrumentUsed;
        this.formStatus=formStatus;
    }

    public void getFormDetails(){

        System.out.println("formId : "+this.formId);
        System.out.println("formName : "+this.formName);
        System.out.println("originCountry : "+this.originCountry);
        System.out.println("originState : "+this.originState);
        System.out.println("styleType : "+this.styleType);
        System.out.println("stepsCount : "+this.stepsCount);
        System.out.println("classical : "+this.classical);
        System.out.println("folk : "+this.folk);
        System.out.println("modern : "+this.modern);
        System.out.println("costumeType : "+this.costumeType);
        System.out.println("musicType : "+this.musicType);
        System.out.println("performers : "+this.performers);
        System.out.println("difficultyLevel : "+this.difficultyLevel);
        System.out.println("durationMinutes : "+this.durationMinutes);
        System.out.println("famousPerformer : "+this.famousPerformer);
        System.out.println("stagePerformance : "+this.stagePerformance);
        System.out.println("rhythmType : "+this.rhythmType);
        System.out.println("trainingLevel : "+this.trainingLevel);
        System.out.println("instrumentUsed : "+this.instrumentUsed);
        System.out.println("formStatus : "+this.formStatus);
    }
}