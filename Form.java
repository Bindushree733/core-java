class Form{

	int formId;
	String formName;
	String difficultyLevel;
	String trainingType;
	String instructor;
	String category;
	int yearsOfPractice;
	double rating;

	public void getFormDetails(){

		System.out.println("Form Id: "+this.formId);
		System.out.println("Form Name: "+this.formName);
		System.out.println("Difficulty Level: "+this.difficultyLevel);
		System.out.println("Training Type: "+this.trainingType);
		System.out.println("Instructor: "+this.instructor);
		System.out.println("Category: "+this.category);
		System.out.println("Years Of Practice: "+this.yearsOfPractice);
		System.out.println("Rating: "+this.rating);
	}
}