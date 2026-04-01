class Government {

    public String competitiveExamNames[] = new String[9];
    int index;

    public boolean addExam(String exam){
        boolean isExamAdded = false;

        if(index < competitiveExamNames.length){
            if(exam != null){
                competitiveExamNames[index++] = exam;
                isExamAdded = true;
            } else {
                System.out.println("invalid");
            }
        } else {
            System.out.println("invalid index range");
        }

        return isExamAdded;
    }

    public void getExams(){
        for(String e : competitiveExamNames){
            System.out.println(e);
        }
    }

    public String getExamByIndex(int index){
        String e = null;

        if(index < competitiveExamNames.length){
            e = competitiveExamNames[index];
        } else {
            System.out.println("invalid index value " + index);
        }

        return e;
    }

    public int getIndexByExam(String exam){
        int i = 0;

        for(String e : competitiveExamNames){
            System.out.println(e);
            if(exam == e){
                return i;
            }
            i++;
        }

        return i;
    }

    
    public boolean updateExam(String existingExam, String updatedExam){
        boolean isUpdated = false;

        if(updatedExam != null){
            for(int i = 0; i < competitiveExamNames.length; i++){
                if(competitiveExamNames[i] == existingExam){
                    competitiveExamNames[i] = updatedExam;
                    isUpdated = true;
                }
            }

            if(isUpdated == false){
                System.out.println("exam not found " + existingExam);
            }

        } else {
            System.out.println("invalid input");
        }

        return isUpdated;
    }

  
    public boolean deleteExam(String exam){
        boolean isDeleted = false;

        if(exam != null){
            for(int i = 0; i < competitiveExamNames.length; i++){

                if(competitiveExamNames[i] == exam){

                    for(int j = i; j < competitiveExamNames.length - 1; j++){
                        competitiveExamNames[j] = competitiveExamNames[j + 1];
                    }

                    competitiveExamNames[competitiveExamNames.length - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if(!isDeleted){
                System.out.println("exam not found " + exam);
            }

        } else {
            System.out.println("invalid input");
        }

        return isDeleted;
    }
	public boolean createCompetitiveExamNames(String competitiveExamNames[], int size) {
        boolean isExamNamesCreated = false;

        if (size == this.competitiveExamNames.length) {
            this.competitiveExamNames = competitiveExamNames;
            isExamNamesCreated = true;
        } else {
            System.out.println("size does not match");
        }

        return isExamNamesCreated;
    }

    public void getCompetitiveExamNames() {
        for (String name : competitiveExamNames) {
            if (name != null && !name.isEmpty()) {
                System.out.println(name);
            } else {
                System.out.println("invalid name");
            }
        }
    }
	
}