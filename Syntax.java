class Syntax {

    int syntaxId;
    String languageName;
    String variableDeclaration;
    String loopType;
    String conditionalStatement;
    String functionDefinition;
    String classDefinition;
    String objectCreation;
    String inheritanceSyntax;
    String interfaceSyntax;
    boolean supportsOOP;
    boolean supportsFunctionalProgramming;
    boolean supportsMultithreading;
    String exceptionHandling;
    String packageDeclaration;
    String importStatement;
    int version;
    String compilerName;
    String creatorName;
    String syntaxStatus;

    public Syntax(int syntaxId,String languageName,String variableDeclaration,
    String loopType,String conditionalStatement,String functionDefinition,
    String classDefinition,String objectCreation,String inheritanceSyntax,
    String interfaceSyntax,boolean supportsOOP,
    boolean supportsFunctionalProgramming,boolean supportsMultithreading,
    String exceptionHandling,String packageDeclaration,
    String importStatement,int version,String compilerName,
    String creatorName,String syntaxStatus){

        this.syntaxId=syntaxId;
        this.languageName=languageName;
        this.variableDeclaration=variableDeclaration;
        this.loopType=loopType;
        this.conditionalStatement=conditionalStatement;
        this.functionDefinition=functionDefinition;
        this.classDefinition=classDefinition;
        this.objectCreation=objectCreation;
        this.inheritanceSyntax=inheritanceSyntax;
        this.interfaceSyntax=interfaceSyntax;
        this.supportsOOP=supportsOOP;
        this.supportsFunctionalProgramming=supportsFunctionalProgramming;
        this.supportsMultithreading=supportsMultithreading;
        this.exceptionHandling=exceptionHandling;
        this.packageDeclaration=packageDeclaration;
        this.importStatement=importStatement;
        this.version=version;
        this.compilerName=compilerName;
        this.creatorName=creatorName;
        this.syntaxStatus=syntaxStatus;
    }

    public void getSyntaxDetails(){

        System.out.println("------");
        System.out.println("Syntax Details");
        System.out.println("syntaxId : "+this.syntaxId);
        System.out.println("languageName : "+this.languageName);
        System.out.println("variableDeclaration : "+this.variableDeclaration);
        System.out.println("loopType : "+this.loopType);
        System.out.println("conditionalStatement : "+this.conditionalStatement);
        System.out.println("functionDefinition : "+this.functionDefinition);
        System.out.println("classDefinition : "+this.classDefinition);
        System.out.println("objectCreation : "+this.objectCreation);
        System.out.println("inheritanceSyntax : "+this.inheritanceSyntax);
        System.out.println("interfaceSyntax : "+this.interfaceSyntax);
        System.out.println("supportsOOP : "+this.supportsOOP);
        System.out.println("supportsFunctionalProgramming : "+this.supportsFunctionalProgramming);
        System.out.println("supportsMultithreading : "+this.supportsMultithreading);
        System.out.println("exceptionHandling : "+this.exceptionHandling);
        System.out.println("packageDeclaration : "+this.packageDeclaration);
        System.out.println("importStatement : "+this.importStatement);
        System.out.println("version : "+this.version);
        System.out.println("compilerName : "+this.compilerName);
        System.out.println("creatorName : "+this.creatorName);
        System.out.println("syntaxStatus : "+this.syntaxStatus);
    }
}