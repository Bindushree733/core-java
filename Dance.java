class Dance{

	int danceId;
	String danceName;
	String originCountry;
	String style;
	String costume;
	String musicType;
	int performers;
	double duration;

	Form form;

	public void getFormDetails(){

		System.out.println("Dance Id: "+this.danceId);
		System.out.println("Dance Name: "+this.danceName);
		System.out.println("Origin Country: "+this.originCountry);
		System.out.println("Style: "+this.style);
		System.out.println("Costume: "+this.costume);
		System.out.println("Music Type: "+this.musicType);
		System.out.println("Performers: "+this.performers);
		System.out.println("Duration: "+this.duration);

		this.form.getFormDetails();

		System.out.println("-------------------------------------");
	}
}