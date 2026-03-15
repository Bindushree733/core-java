class Formula1Executor{

	public static void main(String[] args){

	Formula1 f1=new Formula1();
	f1.raceId=1; f1.raceName="Monaco GP"; f1.location="Monaco"; f1.laps=78; f1.sponsor="Rolex"; f1.prizeMoney=5000000;
	Franchise fr1=new Franchise();
	fr1.franchiseId=101; fr1.franchiseName="Ferrari"; fr1.teamOwner="John Elkann"; fr1.country="Italy"; fr1.drivers=2; fr1.teamBudget=350000000;
	f1.franchise=fr1;

	Formula1 f2=new Formula1();
	f2.raceId=2; f2.raceName="British GP"; f2.location="UK"; f2.laps=52; f2.sponsor="Petronas"; f2.prizeMoney=4500000;
	Franchise fr2=new Franchise();
	fr2.franchiseId=102; fr2.franchiseName="Mercedes"; fr2.teamOwner="Toto Wolff"; fr2.country="Germany"; fr2.drivers=2; fr2.teamBudget=330000000;
	f2.franchise=fr2;

	Formula1 f3=new Formula1();
	f3.raceId=3; f3.raceName="Italian GP"; f3.location="Monza"; f3.laps=53; f3.sponsor="Heineken"; f3.prizeMoney=4200000;
	Franchise fr3=new Franchise();
	fr3.franchiseId=103; fr3.franchiseName="Red Bull"; fr3.teamOwner="Christian Horner"; fr3.country="Austria"; fr3.drivers=2; fr3.teamBudget=340000000;
	f3.franchise=fr3;

	Formula1 f4=new Formula1();
	f4.raceId=4; f4.raceName="Australian GP"; f4.location="Melbourne"; f4.laps=58; f4.sponsor="Qantas"; f4.prizeMoney=4000000;
	Franchise fr4=new Franchise();
	fr4.franchiseId=104; fr4.franchiseName="McLaren"; fr4.teamOwner="Zak Brown"; fr4.country="UK"; fr4.drivers=2; fr4.teamBudget=280000000;
	f4.franchise=fr4;

	Formula1 f5=new Formula1();
	f5.raceId=5; f5.raceName="Spanish GP"; f5.location="Barcelona"; f5.laps=66; f5.sponsor="Santander"; f5.prizeMoney=3900000;
	Franchise fr5=new Franchise();
	fr5.franchiseId=105; fr5.franchiseName="Alpine"; fr5.teamOwner="Laurent Rossi"; fr5.country="France"; fr5.drivers=2; fr5.teamBudget=250000000;
	f5.franchise=fr5;

	Formula1 f6=new Formula1();
	f6.raceId=6; f6.raceName="Canadian GP"; f6.location="Canada"; f6.laps=70; f6.sponsor="Pirelli"; f6.prizeMoney=3800000;
	Franchise fr6=new Franchise();
	fr6.franchiseId=106; fr6.franchiseName="Aston Martin"; fr6.teamOwner="Lawrence Stroll"; fr6.country="UK"; fr6.drivers=2; fr6.teamBudget=240000000;
	f6.franchise=fr6;

	Formula1 f7=new Formula1();
	f7.raceId=7; f7.raceName="Japanese GP"; f7.location="Suzuka"; f7.laps=53; f7.sponsor="Honda"; f7.prizeMoney=3700000;
	Franchise fr7=new Franchise();
	fr7.franchiseId=107; fr7.franchiseName="AlphaTauri"; fr7.teamOwner="Franz Tost"; fr7.country="Italy"; fr7.drivers=2; fr7.teamBudget=210000000;
	f7.franchise=fr7;

	Formula1 f8=new Formula1();
	f8.raceId=8; f8.raceName="Singapore GP"; f8.location="Singapore"; f8.laps=61; f8.sponsor="Emirates"; f8.prizeMoney=3600000;
	Franchise fr8=new Franchise();
	fr8.franchiseId=108; fr8.franchiseName="Williams"; fr8.teamOwner="Dorilton"; fr8.country="UK"; fr8.drivers=2; fr8.teamBudget=200000000;
	f8.franchise=fr8;

	Formula1 f9=new Formula1();
	f9.raceId=9; f9.raceName="USA GP"; f9.location="Texas"; f9.laps=56; f9.sponsor="Lenovo"; f9.prizeMoney=3500000;
	Franchise fr9=new Franchise();
	fr9.franchiseId=109; fr9.franchiseName="Haas"; fr9.teamOwner="Gene Haas"; fr9.country="USA"; fr9.drivers=2; fr9.teamBudget=190000000;
	f9.franchise=fr9;

	Formula1 f10=new Formula1();
	f10.raceId=10; f10.raceName="Brazil GP"; f10.location="Sao Paulo"; f10.laps=71; f10.sponsor="Aramco"; f10.prizeMoney=3400000;
	Franchise fr10=new Franchise();
	fr10.franchiseId=110; fr10.franchiseName="Sauber"; fr10.teamOwner="Finn Rausing"; fr10.country="Switzerland"; fr10.drivers=2; fr10.teamBudget=180000000;
	f10.franchise=fr10;

	Formula1 f11=new Formula1();
	f11.raceId=11; f11.raceName="French GP"; f11.location="France"; f11.laps=53; f11.sponsor="Total"; f11.prizeMoney=3300000;
	Franchise fr11=new Franchise();
	fr11.franchiseId=111; fr11.franchiseName="Alfa Romeo"; fr11.teamOwner="Frederic Vasseur"; fr11.country="Italy"; fr11.drivers=2; fr11.teamBudget=170000000;
	f11.franchise=fr11;

	Formula1 f12=new Formula1();
	f12.raceId=12; f12.raceName="Hungarian GP"; f12.location="Hungary"; f12.laps=70; f12.sponsor="Shell"; f12.prizeMoney=3200000;
	Franchise fr12=new Franchise();
	fr12.franchiseId=112; fr12.franchiseName="Toyota"; fr12.teamOwner="Akio Toyoda"; fr12.country="Japan"; fr12.drivers=2; fr12.teamBudget=200000000;
	f12.franchise=fr12;

	Formula1 f13=new Formula1();
	f13.raceId=13; f13.raceName="Qatar GP"; f13.location="Qatar"; f13.laps=57; f13.sponsor="QNB"; f13.prizeMoney=3100000;
	Franchise fr13=new Franchise();
	fr13.franchiseId=113; fr13.franchiseName="Audi"; fr13.teamOwner="Markus Duesmann"; fr13.country="Germany"; fr13.drivers=2; fr13.teamBudget=220000000;
	f13.franchise=fr13;

	Formula1 f14=new Formula1();
	f14.raceId=14; f14.raceName="Saudi GP"; f14.location="Jeddah"; f14.laps=50; f14.sponsor="Aramco"; f14.prizeMoney=3000000;
	Franchise fr14=new Franchise();
	fr14.franchiseId=114; fr14.franchiseName="Ford"; fr14.teamOwner="Jim Farley"; fr14.country="USA"; fr14.drivers=2; fr14.teamBudget=210000000;
	f14.franchise=fr14;

	Formula1 f15=new Formula1();
	f15.raceId=15; f15.raceName="Dutch GP"; f15.location="Netherlands"; f15.laps=72; f15.sponsor="Heineken"; f15.prizeMoney=2900000;
	Franchise fr15=new Franchise();
	fr15.franchiseId=115; fr15.franchiseName="BMW"; fr15.teamOwner="Oliver Zipse"; fr15.country="Germany"; fr15.drivers=2; fr15.teamBudget=230000000;
	f15.franchise=fr15;

	Formula1 f16=new Formula1();
	f16.raceId=16; f16.raceName="Mexican GP"; f16.location="Mexico"; f16.laps=71; f16.sponsor="Telmex"; f16.prizeMoney=2800000;
	Franchise fr16=new Franchise();
	fr16.franchiseId=116; fr16.franchiseName="Honda"; fr16.teamOwner="Toshihiro Mibe"; fr16.country="Japan"; fr16.drivers=2; fr16.teamBudget=210000000;
	f16.franchise=fr16;

	Formula1 f17=new Formula1();
	f17.raceId=17; f17.raceName="Chinese GP"; f17.location="Shanghai"; f17.laps=56; f17.sponsor="Lenovo"; f17.prizeMoney=2700000;
	Franchise fr17=new Franchise();
	fr17.franchiseId=117; fr17.franchiseName="Geely"; fr17.teamOwner="Li Shufu"; fr17.country="China"; fr17.drivers=2; fr17.teamBudget=180000000;
	f17.franchise=fr17;

	Formula1 f18=new Formula1();
	f18.raceId=18; f18.raceName="Indian GP"; f18.location="Noida"; f18.laps=60; f18.sponsor="Tata"; f18.prizeMoney=2600000;
	Franchise fr18=new Franchise();
	fr18.franchiseId=118; fr18.franchiseName="Tata Racing"; fr18.teamOwner="N Chandrasekaran"; fr18.country="India"; fr18.drivers=2; fr18.teamBudget=150000000;
	f18.franchise=fr18;

	Formula1 f19=new Formula1();
	f19.raceId=19; f19.raceName="Korean GP"; f19.location="Seoul"; f19.laps=55; f19.sponsor="Samsung"; f19.prizeMoney=2500000;
	Franchise fr19=new Franchise();
	fr19.franchiseId=119; fr19.franchiseName="Hyundai Racing"; fr19.teamOwner="Chung Eui Sun"; fr19.country="Korea"; fr19.drivers=2; fr19.teamBudget=160000000;
	f19.franchise=fr19;

	Formula1 f20=new Formula1();
	f20.raceId=20; f20.raceName="Abu Dhabi GP"; f20.location="Yas Marina"; f20.laps=58; f20.sponsor="Etihad"; f20.prizeMoney=5500000;
	Franchise fr20=new Franchise();
	fr20.franchiseId=120; fr20.franchiseName="Yas Racing"; fr20.teamOwner="Sheikh Khalifa"; fr20.country="UAE"; fr20.drivers=2; fr20.teamBudget=240000000;
	f20.franchise=fr20;

	f1.getFranchiseDetails();
	f2.getFranchiseDetails();
	f3.getFranchiseDetails();
	f4.getFranchiseDetails();
	f5.getFranchiseDetails();
	f6.getFranchiseDetails();
	f7.getFranchiseDetails();
	f8.getFranchiseDetails();
	f9.getFranchiseDetails();
	f10.getFranchiseDetails();
	f11.getFranchiseDetails();
	f12.getFranchiseDetails();
	f13.getFranchiseDetails();
	f14.getFranchiseDetails();
	f15.getFranchiseDetails();
	f16.getFranchiseDetails();
	f17.getFranchiseDetails();
	f18.getFranchiseDetails();
	f19.getFranchiseDetails();
	f20.getFranchiseDetails();

	}
}