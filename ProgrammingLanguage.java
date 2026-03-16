class ProgrammingLanguage {

    int languageId;
    String languageName;
    String creatorName;
    int createdYear;
    String programmingParadigm;
    String typingDiscipline;
    String licenseType;
    String officialWebsite;
    int latestVersion;
    int popularityRank;
    boolean isOpenSource;
    boolean supportsOOP;
    boolean supportsWebDevelopment;
    boolean supportsAI;
    String primaryUse;
    String compilerName;
    String platform;
    int totalLibraries;
    String communitySize;
    String languageStatus;

    Syntax syntax;

    public ProgrammingLanguage(int languageId,String languageName,
    String creatorName,int createdYear,String programmingParadigm,
    String typingDiscipline,String licenseType,String officialWebsite,
    int latestVersion,int popularityRank,boolean isOpenSource,
    boolean supportsOOP,boolean supportsWebDevelopment,
    boolean supportsAI,String primaryUse,String compilerName,
    String platform,int totalLibraries,String communitySize,
    String languageStatus,Syntax syntax){

        this.languageId=languageId;
        this.languageName=languageName;
        this.creatorName=creatorName;
        this.createdYear=createdYear;
        this.programmingParadigm=programmingParadigm;
        this.typingDiscipline=typingDiscipline;
        this.licenseType=licenseType;
        this.officialWebsite=officialWebsite;
        this.latestVersion=latestVersion;
        this.popularityRank=popularityRank;
        this.isOpenSource=isOpenSource;
        this.supportsOOP=supportsOOP;
        this.supportsWebDevelopment=supportsWebDevelopment;
        this.supportsAI=supportsAI;
        this.primaryUse=primaryUse;
        this.compilerName=compilerName;
        this.platform=platform;
        this.totalLibraries=totalLibraries;
        this.communitySize=communitySize;
        this.languageStatus=languageStatus;
        this.syntax=syntax;
    }

    public void getProgrammingLanguageDetails(){

        System.out.println("------");
        System.out.println("Programming Language Details");
        System.out.println("languageId : "+this.languageId);
        System.out.println("languageName : "+this.languageName);
        System.out.println("creatorName : "+this.creatorName);
        System.out.println("createdYear : "+this.createdYear);
        System.out.println("programmingParadigm : "+this.programmingParadigm);
        System.out.println("typingDiscipline : "+this.typingDiscipline);
        System.out.println("licenseType : "+this.licenseType);
        System.out.println("officialWebsite : "+this.officialWebsite);
        System.out.println("latestVersion : "+this.latestVersion);
        System.out.println("popularityRank : "+this.popularityRank);
        System.out.println("isOpenSource : "+this.isOpenSource);
        System.out.println("supportsOOP : "+this.supportsOOP);
        System.out.println("supportsWebDevelopment : "+this.supportsWebDevelopment);
        System.out.println("supportsAI : "+this.supportsAI);
        System.out.println("primaryUse : "+this.primaryUse);
        System.out.println("compilerName : "+this.compilerName);
        System.out.println("platform : "+this.platform);
        System.out.println("totalLibraries : "+this.totalLibraries);
        System.out.println("communitySize : "+this.communitySize);
        System.out.println("languageStatus : "+this.languageStatus);

        syntax.getSyntaxDetails();
    }
}