class Project {

    int projectId;
    String projectName;
    String projectType;
    String clientName;
    String projectManager;
    String technologyUsed;
    int teamSize;
    int durationMonths;
    double budget;
    String startDate;
    String endDate;
    boolean isAIProject;
    boolean isCloudBased;
    boolean hasMobileApp;
    String developmentMethodology;
    String projectLocation;
    String repositoryLink;
    int completedTasks;
    int pendingTasks;
    String status;

    public Project(int projectId,String projectName,String projectType,
    String clientName,String projectManager,String technologyUsed,
    int teamSize,int durationMonths,double budget,String startDate,
    String endDate,boolean isAIProject,boolean isCloudBased,
    boolean hasMobileApp,String developmentMethodology,
    String projectLocation,String repositoryLink,
    int completedTasks,int pendingTasks,String status){

        this.projectId=projectId;
        this.projectName=projectName;
        this.projectType=projectType;
        this.clientName=clientName;
        this.projectManager=projectManager;
        this.technologyUsed=technologyUsed;
        this.teamSize=teamSize;
        this.durationMonths=durationMonths;
        this.budget=budget;
        this.startDate=startDate;
        this.endDate=endDate;
        this.isAIProject=isAIProject;
        this.isCloudBased=isCloudBased;
        this.hasMobileApp=hasMobileApp;
        this.developmentMethodology=developmentMethodology;
        this.projectLocation=projectLocation;
        this.repositoryLink=repositoryLink;
        this.completedTasks=completedTasks;
        this.pendingTasks=pendingTasks;
        this.status=status;
    }

    public void getProjectDetails(){

        System.out.println("------");
        System.out.println("Project Details");
        System.out.println("projectId : "+this.projectId);
        System.out.println("projectName : "+this.projectName);
        System.out.println("projectType : "+this.projectType);
        System.out.println("clientName : "+this.clientName);
        System.out.println("projectManager : "+this.projectManager);
        System.out.println("technologyUsed : "+this.technologyUsed);
        System.out.println("teamSize : "+this.teamSize);
        System.out.println("durationMonths : "+this.durationMonths);
        System.out.println("budget : "+this.budget);
        System.out.println("startDate : "+this.startDate);
        System.out.println("endDate : "+this.endDate);
        System.out.println("isAIProject : "+this.isAIProject);
        System.out.println("isCloudBased : "+this.isCloudBased);
        System.out.println("hasMobileApp : "+this.hasMobileApp);
        System.out.println("developmentMethodology : "+this.developmentMethodology);
        System.out.println("projectLocation : "+this.projectLocation);
        System.out.println("repositoryLink : "+this.repositoryLink);
        System.out.println("completedTasks : "+this.completedTasks);
        System.out.println("pendingTasks : "+this.pendingTasks);
        System.out.println("status : "+this.status);
    }
}