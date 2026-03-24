class Government {
    String competitiveExamNames[] = new String[9];
    int index;

    public boolean addExam(String exam){
        boolean isAdded = false;

        if(exam != null && !exam.isEmpty()){
            if(index < competitiveExamNames.length){
                competitiveExamNames[index] = exam;
                index++;
                isAdded = true;
            } else {
                System.out.println("Array is full");
            }
        } else {
            System.out.println("Invalid exam name");
        }

        return isAdded;
    }

    public void getExams(){
        for(String e : competitiveExamNames){
            System.out.println(e);
        }
    }
}