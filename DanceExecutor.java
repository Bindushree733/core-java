class DanceExecutor{

	public static void main(String[] args){

	Dance dance1=new Dance();
	dance1.danceId=1;
	dance1.danceName="Bharatanatyam";
	dance1.originCountry="India";
	dance1.style="Classical";
	dance1.costume="Traditional";
	dance1.musicType="Carnatic";
	dance1.performers=5;
	dance1.duration=10;

	Form form1=new Form();
	form1.formId=101;
	form1.formName="Alarippu";
	form1.difficultyLevel="Medium";
	form1.trainingType="Classical";
	form1.instructor="Rukmini";
	form1.category="Stage";
	form1.yearsOfPractice=5;
	form1.rating=4.5;

	dance1.form=form1;


	Dance dance2=new Dance();
	dance2.danceId=2;
	dance2.danceName="Kathak";
	dance2.originCountry="India";
	dance2.style="Classical";
	dance2.costume="Ghagra";
	dance2.musicType="Hindustani";
	dance2.performers=4;
	dance2.duration=12;

	Form form2=new Form();
	form2.formId=102;
	form2.formName="Tatkar";
	form2.difficultyLevel="Hard";
	form2.trainingType="Footwork";
	form2.instructor="Birju";
	form2.category="Stage";
	form2.yearsOfPractice=6;
	form2.rating=4.7;

	dance2.form=form2;


	Dance dance3=new Dance();
	dance3.danceId=3;
	dance3.danceName="HipHop";
	dance3.originCountry="USA";
	dance3.style="Street";
	dance3.costume="Casual";
	dance3.musicType="Rap";
	dance3.performers=6;
	dance3.duration=8;

	Form form3=new Form();
	form3.formId=103;
	form3.formName="Breakdance";
	form3.difficultyLevel="Hard";
	form3.trainingType="Street";
	form3.instructor="Mike";
	form3.category="Competition";
	form3.yearsOfPractice=4;
	form3.rating=4.3;

	dance3.form=form3;


	Dance dance4=new Dance();
	dance4.danceId=4;
	dance4.danceName="Salsa";
	dance4.originCountry="Cuba";
	dance4.style="Latin";
	dance4.costume="Western";
	dance4.musicType="Latin";
	dance4.performers=2;
	dance4.duration=6;

	Form form4=new Form();
	form4.formId=104;
	form4.formName="Cuban Salsa";
	form4.difficultyLevel="Medium";
	form4.trainingType="Couple";
	form4.instructor="Carlos";
	form4.category="Social";
	form4.yearsOfPractice=3;
	form4.rating=4.2;

	dance4.form=form4;


	Dance dance5=new Dance();
	dance5.danceId=5;
	dance5.danceName="Ballet";
	dance5.originCountry="France";
	dance5.style="Classical";
	dance5.costume="Tutu";
	dance5.musicType="Orchestra";
	dance5.performers=3;
	dance5.duration=15;

	Form form5=new Form();
	form5.formId=105;
	form5.formName="Pointe";
	form5.difficultyLevel="Hard";
	form5.trainingType="Classical";
	form5.instructor="Anna";
	form5.category="Stage";
	form5.yearsOfPractice=8;
	form5.rating=4.8;

	dance5.form=form5;


	Dance dance6=new Dance();
	dance6.danceId=6;
	dance6.danceName="Kuchipudi";
	dance6.originCountry="India";
	dance6.style="Classical";
	dance6.costume="Traditional";
	dance6.musicType="Carnatic";
	dance6.performers=4;
	dance6.duration=9;

	Form form6=new Form();
	form6.formId=106;
	form6.formName="Tarangam";
	form6.difficultyLevel="Medium";
	form6.trainingType="Classical";
	form6.instructor="Rao";
	form6.category="Stage";
	form6.yearsOfPractice=5;
	form6.rating=4.4;

	dance6.form=form6;


	Dance dance7=new Dance();
	dance7.danceId=7;
	dance7.danceName="Odissi";
	dance7.originCountry="India";
	dance7.style="Classical";
	dance7.costume="Temple";
	dance7.musicType="Odissi";
	dance7.performers=4;
	dance7.duration=11;

	Form form7=new Form();
	form7.formId=107;
	form7.formName="Mangalacharan";
	form7.difficultyLevel="Medium";
	form7.trainingType="Classical";
	form7.instructor="Kelucharan";
	form7.category="Stage";
	form7.yearsOfPractice=7;
	form7.rating=4.6;

	dance7.form=form7;


	Dance dance8=new Dance();
	dance8.danceId=8;
	dance8.danceName="Garba";
	dance8.originCountry="India";
	dance8.style="Folk";
	dance8.costume="Chaniya";
	dance8.musicType="Gujarati";
	dance8.performers=10;
	dance8.duration=7;

	Form form8=new Form();
	form8.formId=108;
	form8.formName="Dandiya";
	form8.difficultyLevel="Easy";
	form8.trainingType="Folk";
	form8.instructor="Mehta";
	form8.category="Festival";
	form8.yearsOfPractice=2;
	form8.rating=4.0;

	dance8.form=form8;
	
		Dance dance9=new Dance();
	dance9.danceId=9;
	dance9.danceName="Flamenco";
	dance9.originCountry="Spain";
	dance9.style="Latin";
	dance9.costume="Dress";
	dance9.musicType="Spanish";
	dance9.performers=3;
	dance9.duration=9;

	Form form9=new Form();
	form9.formId=109;
	form9.formName="Zapateado";
	form9.difficultyLevel="Hard";
	form9.trainingType="Footwork";
	form9.instructor="Maria";
	form9.category="Stage";
	form9.yearsOfPractice=6;
	form9.rating=4.6;

	dance9.form=form9;


	Dance dance10=new Dance();
	dance10.danceId=10;
	dance10.danceName="Tap Dance";
	dance10.originCountry="USA";
	dance10.style="Modern";
	dance10.costume="Shoes";
	dance10.musicType="Jazz";
	dance10.performers=2;
	dance10.duration=6;

	Form form10=new Form();
	form10.formId=110;
	form10.formName="Rhythm Tap";
	form10.difficultyLevel="Medium";
	form10.trainingType="Modern";
	form10.instructor="Tony";
	form10.category="Stage";
	form10.yearsOfPractice=4;
	form10.rating=4.2;

	dance10.form=form10;


	Dance dance11=new Dance();
	dance11.danceId=11;
	dance11.danceName="Bhangra";
	dance11.originCountry="India";
	dance11.style="Folk";
	dance11.costume="Kurta";
	dance11.musicType="Punjabi";
	dance11.performers=8;
	dance11.duration=7;

	Form form11=new Form();
	form11.formId=111;
	form11.formName="Jhumar";
	form11.difficultyLevel="Easy";
	form11.trainingType="Folk";
	form11.instructor="Singh";
	form11.category="Festival";
	form11.yearsOfPractice=2;
	form11.rating=4.1;

	dance11.form=form11;


	Dance dance12=new Dance();
	dance12.danceId=12;
	dance12.danceName="Tango";
	dance12.originCountry="Argentina";
	dance12.style="Latin";
	dance12.costume="Formal";
	dance12.musicType="Tango";
	dance12.performers=2;
	dance12.duration=8;

	Form form12=new Form();
	form12.formId=112;
	form12.formName="Argentine Tango";
	form12.difficultyLevel="Hard";
	form12.trainingType="Couple";
	form12.instructor="Carlos";
	form12.category="Stage";
	form12.yearsOfPractice=5;
	form12.rating=4.5;

	dance12.form=form12;


	Dance dance13=new Dance();
	dance13.danceId=13;
	dance13.danceName="Waltz";
	dance13.originCountry="Austria";
	dance13.style="Ballroom";
	dance13.costume="Formal";
	dance13.musicType="Classical";
	dance13.performers=2;
	dance13.duration=6;

	Form form13=new Form();
	form13.formId=113;
	form13.formName="Viennese Waltz";
	form13.difficultyLevel="Medium";
	form13.trainingType="Ballroom";
	form13.instructor="Anna";
	form13.category="Competition";
	form13.yearsOfPractice=4;
	form13.rating=4.3;

	dance13.form=form13;


	Dance dance14=new Dance();
	dance14.danceId=14;
	dance14.danceName="ChaCha";
	dance14.originCountry="Cuba";
	dance14.style="Latin";
	dance14.costume="Latin Dress";
	dance14.musicType="Latin";
	dance14.performers=2;
	dance14.duration=6;

	Form form14=new Form();
	form14.formId=114;
	form14.formName="ChaCha Basic";
	form14.difficultyLevel="Medium";
	form14.trainingType="Latin";
	form14.instructor="Diego";
	form14.category="Competition";
	form14.yearsOfPractice=3;
	form14.rating=4.2;

	dance14.form=form14;


	Dance dance15=new Dance();
	dance15.danceId=15;
	dance15.danceName="Samba";
	dance15.originCountry="Brazil";
	dance15.style="Latin";
	dance15.costume="Carnival";
	dance15.musicType="Samba";
	dance15.performers=4;
	dance15.duration=7;

	Form form15=new Form();
	form15.formId=115;
	form15.formName="Brazilian Samba";
	form15.difficultyLevel="Hard";
	form15.trainingType="Latin";
	form15.instructor="Rafael";
	form15.category="Festival";
	form15.yearsOfPractice=6;
	form15.rating=4.6;

	dance15.form=form15;


	Dance dance16=new Dance();
	dance16.danceId=16;
	dance16.danceName="Contemporary";
	dance16.originCountry="USA";
	dance16.style="Modern";
	dance16.costume="FreeStyle";
	dance16.musicType="Instrumental";
	dance16.performers=3;
	dance16.duration=9;

	Form form16=new Form();
	form16.formId=116;
	form16.formName="Modern Flow";
	form16.difficultyLevel="Medium";
	form16.trainingType="Modern";
	form16.instructor="Emma";
	form16.category="Stage";
	form16.yearsOfPractice=4;
	form16.rating=4.3;

	dance16.form=form16;


	Dance dance17=new Dance();
	dance17.danceId=17;
	dance17.danceName="Jazz";
	dance17.originCountry="USA";
	dance17.style="Modern";
	dance17.costume="Jazz Costume";
	dance17.musicType="Jazz";
	dance17.performers=4;
	dance17.duration=7;

	Form form17=new Form();
	form17.formId=117;
	form17.formName="Jazz Funk";
	form17.difficultyLevel="Medium";
	form17.trainingType="Modern";
	form17.instructor="Kevin";
	form17.category="Competition";
	form17.yearsOfPractice=3;
	form17.rating=4.2;

	dance17.form=form17;


	Dance dance18=new Dance();
	dance18.danceId=18;
	dance18.danceName="Breakdance";
	dance18.originCountry="USA";
	dance18.style="Street";
	dance18.costume="StreetWear";
	dance18.musicType="HipHop";
	dance18.performers=5;
	dance18.duration=6;

	Form form18=new Form();
	form18.formId=118;
	form18.formName="Power Move";
	form18.difficultyLevel="Hard";
	form18.trainingType="Street";
	form18.instructor="Mike";
	form18.category="Battle";
	form18.yearsOfPractice=5;
	form18.rating=4.5;

	dance18.form=form18;


	Dance dance19=new Dance();
	dance19.danceId=19;
	dance19.danceName="Kathakali";
	dance19.originCountry="India";
	dance19.style="Classical";
	dance19.costume="Makeup";
	dance19.musicType="Carnatic";
	dance19.performers=6;
	dance19.duration=12;

	Form form19=new Form();
	form19.formId=119;
	form19.formName="Keli";
	form19.difficultyLevel="Hard";
	form19.trainingType="Classical";
	form19.instructor="Menon";
	form19.category="Temple";
	form19.yearsOfPractice=7;
	form19.rating=4.7;

	dance19.form=form19;


	Dance dance20=new Dance();
	dance20.danceId=20;
	dance20.danceName="Lavani";
	dance20.originCountry="India";
	dance20.style="Folk";
	dance20.costume="Nauvari Saree";
	dance20.musicType="Marathi";
	dance20.performers=3;
	dance20.duration=8;

	Form form20=new Form();
	form20.formId=120;
	form20.formName="Traditional Lavani";
	form20.difficultyLevel="Medium";
	form20.trainingType="Folk";
	form20.instructor="Shobha";
	form20.category="Stage";
	form20.yearsOfPractice=4;
	form20.rating=4.4;

	dance20.form=form20;
	
	dance1.getFormDetails();
dance2.getFormDetails();
dance3.getFormDetails();
dance4.getFormDetails();
dance5.getFormDetails();
dance6.getFormDetails();
dance7.getFormDetails();
dance8.getFormDetails();
dance9.getFormDetails();
dance10.getFormDetails();
dance11.getFormDetails();
dance12.getFormDetails();
dance13.getFormDetails();
dance14.getFormDetails();
dance15.getFormDetails();
dance16.getFormDetails();
dance17.getFormDetails();
dance18.getFormDetails();
dance19.getFormDetails();
dance20.getFormDetails();

}
}