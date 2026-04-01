class GovernmentExecutor {

    public static void main(String[] args){

        Government gov = new Government();

        gov.addExam("UPSC Civil Services");
        gov.addExam("SSC CGL");
        gov.addExam("SSC CHSL");
        gov.addExam("IBPS PO");
        gov.addExam("IBPS Clerk");
        gov.addExam("RRB NTPC");
        gov.addExam("RRB Group D");
        gov.addExam("State PSC");
        gov.addExam("NDA Exam");

        System.out.println("Government Competitive Exams:");
        gov.getExams();

        int i = 2;
        String name = gov.getExamByIndex(i);
        System.out.println("the exam at index " + i + " is " + name);

        String exam = "SSC CGL";
        int index = gov.getIndexByExam(exam);
        System.out.println("the index at " + exam + " is " + index);

      
        boolean updated = gov.updateExam("SSC CGL", "SSC CGL Tier 1");
        System.out.println("Exam updated: " + updated);

        
        boolean deleted = gov.deleteExam("IBPS Clerk");
        System.out.println("Exam deleted: " + deleted);

      
        System.out.println("Final Exam List:");
        gov.getExams();
		
		Government gov1 = new Government();

        String exams[] = {
            "UPSC", "KPSC", "SSC", "IBPS",
            "RRB", "NDA", "CDS", "GATE", "NEET"
        };

        gov1.createCompetitiveExamNames(exams, 9);
        gov1.getCompetitiveExamNames();
    }
}