class Syntax {

    int syntaxId;
    String syntaxName;
    String programmingLanguage;
    String syntaxType;
    String exampleCode;
    String keywordUsed;
    String operatorUsed;
    String description;
    boolean requiresSemicolon;
    boolean usesBrackets;
    boolean usesIndentation;
    String complexityLevel;
    String purpose;
    String commonError;
    String compilerMessage;
    String documentationLink;
    String supportedVersion;
    String usageArea;
    int popularityRank;
    String syntaxStatus;

    public void getSyntaxDetails(){

        System.out.println("-------");
        System.out.println("The Syntax details : ");
        System.out.println("The syntaxName : "+this.syntaxName);
        System.out.println("The programmingLanguage : "+this.programmingLanguage);
        System.out.println("The syntaxType : "+this.syntaxType);
        System.out.println("The exampleCode : "+this.exampleCode);
        System.out.println("The keywordUsed : "+this.keywordUsed);
        System.out.println("The operatorUsed : "+this.operatorUsed);
        System.out.println("The description : "+this.description);
        System.out.println("The requiresSemicolon : "+this.requiresSemicolon);
        System.out.println("The usesBrackets : "+this.usesBrackets);
        System.out.println("The usesIndentation : "+this.usesIndentation);
        System.out.println("The complexityLevel : "+this.complexityLevel);
        System.out.println("The purpose : "+this.purpose);
        System.out.println("The commonError : "+this.commonError);
        System.out.println("The compilerMessage : "+this.compilerMessage);
        System.out.println("The documentationLink : "+this.documentationLink);
        System.out.println("The supportedVersion : "+this.supportedVersion);
        System.out.println("The usageArea : "+this.usageArea);
        System.out.println("The popularityRank : "+this.popularityRank);
        System.out.println("The syntaxStatus : "+this.syntaxStatus);
    }
}