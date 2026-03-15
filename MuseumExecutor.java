class MuseumExecutor{

	public static void main(String[] args){

	Museum m1=new Museum();
	m1.museumId=1;
	m1.museumName="National Museum";
	m1.location="Delhi";
	m1.establishedYear=1949;
	m1.founder="Government of India";
	m1.totalArtifacts=200000;
	m1.entryFee=50;
	m1.rating=5;

	Diamond d1=new Diamond();
	d1.diamondId=101;
	d1.diamondName="Kohinoor";
	d1.carat=105.6;
	d1.color="Colorless";
	d1.clarity="Flawless";
	d1.originCountry="India";
	d1.price=100000000;
	d1.rare=true;

	m1.diamond=d1;


	Museum m2=new Museum();
	m2.museumId=2;
	m2.museumName="British Museum";
	m2.location="London";
	m2.establishedYear=1753;
	m2.founder="Sir Hans Sloane";
	m2.totalArtifacts=8000000;
	m2.entryFee=0;
	m2.rating=5;

	Diamond d2=new Diamond();
	d2.diamondId=102;
	d2.diamondName="Cullinan";
	d2.carat=3106;
	d2.color="Colorless";
	d2.clarity="Flawless";
	d2.originCountry="South Africa";
	d2.price=200000000;
	d2.rare=true;

	m2.diamond=d2;


	Museum m3=new Museum();
	m3.museumId=3;
	m3.museumName="Louvre Museum";
	m3.location="Paris";
	m3.establishedYear=1793;
	m3.founder="French Government";
	m3.totalArtifacts=380000;
	m3.entryFee=15;
	m3.rating=5;

	Diamond d3=new Diamond();
	d3.diamondId=103;
	d3.diamondName="Hope Diamond";
	d3.carat=45.52;
	d3.color="Blue";
	d3.clarity="Very Rare";
	d3.originCountry="India";
	d3.price=350000000;
	d3.rare=true;

	m3.diamond=d3;


	Museum m4=new Museum();
	m4.museumId=4;
	m4.museumName="Metropolitan Museum";
	m4.location="New York";
	m4.establishedYear=1870;
	m4.founder="American Society";
	m4.totalArtifacts=2000000;
	m4.entryFee=25;
	m4.rating=5;

	Diamond d4=new Diamond();
	d4.diamondId=104;
	d4.diamondName="Pink Star";
	d4.carat=59.6;
	d4.color="Pink";
	d4.clarity="Flawless";
	d4.originCountry="Africa";
	d4.price=71000000;
	d4.rare=true;

	m4.diamond=d4;


	Museum m5=new Museum();
	m5.museumId=5;
	m5.museumName="Indian Museum";
	m5.location="Kolkata";
	m5.establishedYear=1814;
	m5.founder="Asiatic Society";
	m5.totalArtifacts=100000;
	m5.entryFee=20;
	m5.rating=4;

	Diamond d5=new Diamond();
	d5.diamondId=105;
	d5.diamondName="Regent Diamond";
	d5.carat=140.6;
	d5.color="White";
	d5.clarity="Flawless";
	d5.originCountry="India";
	d5.price=60000000;
	d5.rare=true;

	m5.diamond=d5;
	
		Museum m6=new Museum();
	m6.museumId=6;
	m6.museumName="State Museum";
	m6.location="Hyderabad";
	m6.establishedYear=1930;
	m6.founder="State Government";
	m6.totalArtifacts=70000;
	m6.entryFee=30;
	m6.rating=4;

	Diamond d6=new Diamond();
	d6.diamondId=106;
	d6.diamondName="Blue Moon";
	d6.carat=12.03;
	d6.color="Blue";
	d6.clarity="Flawless";
	d6.originCountry="South Africa";
	d6.price=48000000;
	d6.rare=true;

	m6.diamond=d6;


	Museum m7=new Museum();
	m7.museumId=7;
	m7.museumName="City Museum";
	m7.location="Mumbai";
	m7.establishedYear=1922;
	m7.founder="City Council";
	m7.totalArtifacts=60000;
	m7.entryFee=40;
	m7.rating=4;

	Diamond d7=new Diamond();
	d7.diamondId=107;
	d7.diamondName="Centenary Diamond";
	d7.carat=273.85;
	d7.color="Colorless";
	d7.clarity="Flawless";
	d7.originCountry="South Africa";
	d7.price=90000000;
	d7.rare=true;

	m7.diamond=d7;


	Museum m8=new Museum();
	m8.museumId=8;
	m8.museumName="History Museum";
	m8.location="Chennai";
	m8.establishedYear=1950;
	m8.founder="State Government";
	m8.totalArtifacts=55000;
	m8.entryFee=25;
	m8.rating=4;

	Diamond d8=new Diamond();
	d8.diamondId=108;
	d8.diamondName="Taylor Burton";
	d8.carat=69.42;
	d8.color="White";
	d8.clarity="Very Rare";
	d8.originCountry="South Africa";
	d8.price=30000000;
	d8.rare=true;

	m8.diamond=d8;


	Museum m9=new Museum();
	m9.museumId=9;
	m9.museumName="Art Museum";
	m9.location="Bangalore";
	m9.establishedYear=1965;
	m9.founder="Private Trust";
	m9.totalArtifacts=45000;
	m9.entryFee=35;
	m9.rating=4;

	Diamond d9=new Diamond();
	d9.diamondId=109;
	d9.diamondName="Dresden Green";
	d9.carat=41;
	d9.color="Green";
	d9.clarity="Rare";
	d9.originCountry="India";
	d9.price=20000000;
	d9.rare=true;

	m9.diamond=d9;


	Museum m10=new Museum();
	m10.museumId=10;
	m10.museumName="Science Museum";
	m10.location="Pune";
	m10.establishedYear=1975;
	m10.founder="Government";
	m10.totalArtifacts=50000;
	m10.entryFee=20;
	m10.rating=4;

	Diamond d10=new Diamond();
	d10.diamondId=110;
	d10.diamondName="Great Mogul";
	d10.carat=280;
	d10.color="White";
	d10.clarity="Very Rare";
	d10.originCountry="India";
	d10.price=95000000;
	d10.rare=true;

	m10.diamond=d10;


	Museum m11=new Museum();
	m11.museumId=11;
	m11.museumName="Heritage Museum";
	m11.location="Jaipur";
	m11.establishedYear=1980;
	m11.founder="Royal Family";
	m11.totalArtifacts=30000;
	m11.entryFee=50;
	m11.rating=5;

	Diamond d11=new Diamond();
	d11.diamondId=111;
	d11.diamondName="Florentine Diamond";
	d11.carat=137.2;
	d11.color="Yellow";
	d11.clarity="Rare";
	d11.originCountry="India";
	d11.price=75000000;
	d11.rare=true;

	m11.diamond=d11;


	Museum m12=new Museum();
	m12.museumId=12;
	m12.museumName="Cultural Museum";
	m12.location="Lucknow";
	m12.establishedYear=1990;
	m12.founder="State Government";
	m12.totalArtifacts=28000;
	m12.entryFee=20;
	m12.rating=3;

	Diamond d12=new Diamond();
	d12.diamondId=112;
	d12.diamondName="Golden Jubilee";
	d12.carat=545;
	d12.color="Yellow";
	d12.clarity="Rare";
	d12.originCountry="South Africa";
	d12.price=100000000;
	d12.rare=true;

	m12.diamond=d12;


	Museum m13=new Museum();
	m13.museumId=13;
	m13.museumName="National Art Gallery";
	m13.location="Delhi";
	m13.establishedYear=2000;
	m13.founder="Government";
	m13.totalArtifacts=35000;
	m13.entryFee=60;
	m13.rating=5;

	Diamond d13=new Diamond();
	d13.diamondId=113;
	d13.diamondName="Millennium Star";
	d13.carat=203.04;
	d13.color="Colorless";
	d13.clarity="Flawless";
	d13.originCountry="Congo";
	d13.price=120000000;
	d13.rare=true;

	m13.diamond=d13;


	Museum m14=new Museum();
	m14.museumId=14;
	m14.museumName="Royal Museum";
	m14.location="Udaipur";
	m14.establishedYear=1985;
	m14.founder="Royal Trust";
	m14.totalArtifacts=20000;
	m14.entryFee=45;
	m14.rating=4;

	Diamond d14=new Diamond();
	d14.diamondId=114;
	d14.diamondName="De Beers Centenary";
	d14.carat=273.85;
	d14.color="Colorless";
	d14.clarity="Flawless";
	d14.originCountry="South Africa";
	d14.price=110000000;
	d14.rare=true;

	m14.diamond=d14;


	Museum m15=new Museum();
	m15.museumId=15;
	m15.museumName="Antique Museum";
	m15.location="Kolkata";
	m15.establishedYear=1970;
	m15.founder="Private Trust";
	m15.totalArtifacts=25000;
	m15.entryFee=30;
	m15.rating=4;

	Diamond d15=new Diamond();
	d15.diamondId=115;
	d15.diamondName="Wittelsbach Diamond";
	d15.carat=35.56;
	d15.color="Blue";
	d15.clarity="Rare";
	d15.originCountry="India";
	d15.price=80000000;
	d15.rare=true;

	m15.diamond=d15;
	
		Museum m16=new Museum();
	m16.museumId=16;
	m16.museumName="Archaeology Museum";
	m16.location="Patna";
	m16.establishedYear=1988;
	m16.founder="State Government";
	m16.totalArtifacts=18000;
	m16.entryFee=25;
	m16.rating=3;

	Diamond d16=new Diamond();
	d16.diamondId=116;
	d16.diamondName="Sancy Diamond";
	d16.carat=55.23;
	d16.color="Pale Yellow";
	d16.clarity="Rare";
	d16.originCountry="India";
	d16.price=50000000;
	d16.rare=true;

	m16.diamond=d16;


	Museum m17=new Museum();
	m17.museumId=17;
	m17.museumName="Historical Museum";
	m17.location="Ahmedabad";
	m17.establishedYear=1995;
	m17.founder="City Trust";
	m17.totalArtifacts=22000;
	m17.entryFee=35;
	m17.rating=4;

	Diamond d17=new Diamond();
	d17.diamondId=117;
	d17.diamondName="Paragon Diamond";
	d17.carat=137.82;
	d17.color="Blue";
	d17.clarity="Very Rare";
	d17.originCountry="Brazil";
	d17.price=95000000;
	d17.rare=true;

	m17.diamond=d17;


	Museum m18=new Museum();
	m18.museumId=18;
	m18.museumName="Royal Heritage Museum";
	m18.location="Jodhpur";
	m18.establishedYear=1978;
	m18.founder="Royal Family";
	m18.totalArtifacts=30000;
	m18.entryFee=55;
	m18.rating=5;

	Diamond d18=new Diamond();
	d18.diamondId=118;
	d18.diamondName="Orlov Diamond";
	d18.carat=189.62;
	d18.color="White";
	d18.clarity="Rare";
	d18.originCountry="India";
	d18.price=85000000;
	d18.rare=true;

	m18.diamond=d18;


	Museum m19=new Museum();
	m19.museumId=19;
	m19.museumName="Ancient Art Museum";
	m19.location="Varanasi";
	m19.establishedYear=1960;
	m19.founder="Cultural Trust";
	m19.totalArtifacts=15000;
	m19.entryFee=20;
	m19.rating=3;

	Diamond d19=new Diamond();
	d19.diamondId=119;
	d19.diamondName="Star of Africa";
	d19.carat=530.2;
	d19.color="Colorless";
	d19.clarity="Flawless";
	d19.originCountry="South Africa";
	d19.price=150000000;
	d19.rare=true;

	m19.diamond=d19;


	Museum m20=new Museum();
	m20.museumId=20;
	m20.museumName="Global Museum";
	m20.location="Dubai";
	m20.establishedYear=2005;
	m20.founder="International Trust";
	m20.totalArtifacts=40000;
	m20.entryFee=70;
	m20.rating=5;

	Diamond d20=new Diamond();
	d20.diamondId=120;
	d20.diamondName="Pink Legacy";
	d20.carat=18.96;
	d20.color="Pink";
	d20.clarity="Flawless";
	d20.originCountry="South Africa";
	d20.price=50000000;
	d20.rare=true;

	m20.diamond=d20;
	
	m1.getDiamondDetails();
m2.getDiamondDetails();
m3.getDiamondDetails();
m4.getDiamondDetails();
m5.getDiamondDetails();
m6.getDiamondDetails();
m7.getDiamondDetails();
m8.getDiamondDetails();
m9.getDiamondDetails();
m10.getDiamondDetails();
m11.getDiamondDetails();
m12.getDiamondDetails();
m13.getDiamondDetails();
m14.getDiamondDetails();
m15.getDiamondDetails();
m16.getDiamondDetails();
m17.getDiamondDetails();
m18.getDiamondDetails();
m19.getDiamondDetails();
m20.getDiamondDetails();
	}
}

	
	
	


