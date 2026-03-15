class ProgrammingLanguageSyntaxRunner {

    public static void main(String[] args) {

        ProgrammingLanguage language = new ProgrammingLanguage();

        language.languageId = 1;
        language.languageName = "Java";
        language.creatorName = "James Gosling";
        language.createdYear = 1995;
        language.languageType = "High Level";
        language.paradigm = "Object Oriented";
        language.isObjectOriented = true;
        language.isPlatformIndependent = true;
        language.isCompiled = true;
        language.isInterpreted = false;
        language.popularFramework = "Spring";
        language.primaryUse = "Enterprise Applications";
        language.officialWebsite = "www.oracle.com/java";
        language.latestVersion = "Java 21";
        language.totalDevelopers = 9000000;
        language.supportedPlatforms = "Windows, Linux, Mac";
        language.fileExtension = ".java";
        language.companyOwner = "Oracle";
        language.popularityRank = 2;
        language.languageStatus = "Active";

        


        Syntax syntax = new Syntax();
        language.syntax=syntax;
        syntax.syntaxId = 101;
        syntax.syntaxName = "If Statement";
        syntax.programmingLanguage = "Java";
        syntax.syntaxType = "Conditional";
        syntax.exampleCode = "if(a > b){}";
        syntax.keywordUsed = "if";
        syntax.operatorUsed = ">";
        syntax.description = "Used for decision making";
        syntax.requiresSemicolon = false;
        syntax.usesBrackets = true;
        syntax.usesIndentation = true;
        syntax.complexityLevel = "Easy";
        syntax.purpose = "Control Flow";
        syntax.commonError = "Missing braces";
        syntax.compilerMessage = "Syntax Error";
        syntax.documentationLink = "docs.oracle.com";
        syntax.supportedVersion = "Java 8+";
        syntax.usageArea = "Programming Logic";
        syntax.popularityRank = 1;
        syntax.syntaxStatus = "Valid";

        language.getProgrammingLanguageDetails();
    }
}