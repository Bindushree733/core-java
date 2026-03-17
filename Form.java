class Form {

    int formId;
    String formName;
    String difficultyLevel;
    String trainingType;
    String instructor;
    String category;
    int yearsOfPractice;
    double rating;

    Form(int formId, String formName, String difficultyLevel,
         String trainingType, String instructor, String category,
         int yearsOfPractice, double rating) {

        this.formId = formId;
        this.formName = formName;
        this.difficultyLevel = difficultyLevel;
        this.trainingType = trainingType;
        this.instructor = instructor;
        this.category = category;
        this.yearsOfPractice = yearsOfPractice;
        this.rating = rating;
    }

    public void getFormDetails() {

        System.out.println("Form Id: " + formId);
        System.out.println("Form Name: " + formName);
        System.out.println("Difficulty Level: " + difficultyLevel);
        System.out.println("Training Type: " + trainingType);
        System.out.println("Instructor: " + instructor);
        System.out.println("Category: " + category);
        System.out.println("Years Of Practice: " + yearsOfPractice);
        System.out.println("Rating: " + rating);
    }
}