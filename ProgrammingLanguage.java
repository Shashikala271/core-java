class ProgrammingLanguage {

    int languageId;
    String languageName;
    String creatorName;
    int createdYear;
    String languageType;
    String paradigm;
    boolean isObjectOriented;
    boolean isPlatformIndependent;
    boolean isCompiled;
    boolean isInterpreted;
    String popularFramework;
    String primaryUse;
    String officialWebsite;
    String latestVersion;
    int totalDevelopers;
    String supportedPlatforms;
    String fileExtension;
    String companyOwner;
    int popularityRank;
    String languageStatus;
	Syntax syntax;

    public void getProgrammingLanguageDetails(){

        System.out.println("-------");
        System.out.println("The Programming Language details : ");
        System.out.println("The languageName : "+this.languageName);
        System.out.println("The creatorName : "+this.creatorName);
        System.out.println("The createdYear : "+this.createdYear);
        System.out.println("The languageType : "+this.languageType);
        System.out.println("The paradigm : "+this.paradigm);
        System.out.println("The isObjectOriented : "+this.isObjectOriented);
        System.out.println("The isPlatformIndependent : "+this.isPlatformIndependent);
        System.out.println("The isCompiled : "+this.isCompiled);
        System.out.println("The isInterpreted : "+this.isInterpreted);
        System.out.println("The popularFramework : "+this.popularFramework);
        System.out.println("The primaryUse : "+this.primaryUse);
        System.out.println("The officialWebsite : "+this.officialWebsite);
        System.out.println("The latestVersion : "+this.latestVersion);
        System.out.println("The totalDevelopers : "+this.totalDevelopers);
        System.out.println("The supportedPlatforms : "+this.supportedPlatforms);
        System.out.println("The fileExtension : "+this.fileExtension);
        System.out.println("The companyOwner : "+this.companyOwner);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The languageStatus : "+this.languageStatus);
		syntax.getSyntaxDetails();
    }
}