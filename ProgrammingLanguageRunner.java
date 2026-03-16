class ProgrammingLanguageRunner {

    public static void main(String[] program) {

        Syntax syntax = new Syntax(
        101,"Java",
        "int a = 10",
        "for loop",
        "if else",
        "void method()",
        "class Demo",
        "new Demo()",
        "extends",
        "implements",
        true,true,true,
        "try catch",
        "package com.demo",
        "import java.util.*",
        17,
        "Javac",
        "James Gosling",
        "Active");

        ProgrammingLanguage language = new ProgrammingLanguage(
        1,"Java",
        "James Gosling",
        1995,
        "Object Oriented",
        "Static",
        "GPL",
        "www.java.com",
        17,
        2,
        true,true,true,true,
        "Enterprise Applications",
        "Javac",
        "JVM",
        10000,
        "Large",
        "Active",
        syntax);

        language.getProgrammingLanguageDetails();
    }
}