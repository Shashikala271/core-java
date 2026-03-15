class Project {

    int projectId;
    String projectName;
    String projectType;
    String clientName;
    String projectManager;
    int teamSize;
    double projectBudget;
    String startDate;
    String endDate;
    String projectStatus;
    String technologyUsed;
    String programmingLanguage;
    boolean isCompleted;
    boolean isOngoing;
    boolean isClientProject;
    String department;
    int projectDurationMonths;
    String projectLocation;
    String priorityLevel;
    String projectDescription;

    public void getProjectDetails(){

        System.out.println("-------");
        System.out.println("The Project details : ");
        System.out.println("The projectName : "+this.projectName);
        System.out.println("The projectType : "+this.projectType);
        System.out.println("The clientName : "+this.clientName);
        System.out.println("The projectManager : "+this.projectManager);
        System.out.println("The teamSize : "+this.teamSize);
        System.out.println("The projectBudget : "+this.projectBudget);
        System.out.println("The startDate : "+this.startDate);
        System.out.println("The endDate : "+this.endDate);
        System.out.println("The projectStatus : "+this.projectStatus);
        System.out.println("The technologyUsed : "+this.technologyUsed);
        System.out.println("The programmingLanguage : "+this.programmingLanguage);
        System.out.println("The isCompleted : "+this.isCompleted);
        System.out.println("The isOngoing : "+this.isOngoing);
        System.out.println("The isClientProject : "+this.isClientProject);
        System.out.println("The department : "+this.department);
        System.out.println("The projectDurationMonths : "+this.projectDurationMonths);
        System.out.println("The projectLocation : "+this.projectLocation);
        System.out.println("The priorityLevel : "+this.priorityLevel);
        System.out.println("The projectDescription : "+this.projectDescription);
    }
}