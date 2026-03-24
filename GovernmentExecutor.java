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
    }
}