class GovernmentRunner {

    public static void main(String[] govt){

        Government government = new Government();

        government.addCompetitiveExamName("UPSC Civil Services");
        government.addCompetitiveExamName("SSC CGL");
        government.addCompetitiveExamName("IBPS PO");
        government.addCompetitiveExamName("RRB NTPC");
        government.addCompetitiveExamName("State PSC");
        government.addCompetitiveExamName("GATE");
        government.addCompetitiveExamName("NEET");
        government.addCompetitiveExamName("JEE Advanced");
        government.addCompetitiveExamName("LIC AAO");

        government.getCompetitiveExamNameDetails();
    }
}