class RhythmsExecutor{

	public static void main(String[] args){

	Rhythms r1=new Rhythms();
	r1.rhythmId=1;
	r1.rhythmName="Classical Beat";
	r1.genre="Classical";
	r1.origin="India";
	r1.tempo=90;
	r1.composer="Ravi Shankar";
	r1.duration=5.5;
	r1.popularity=9;

	MusicInstrument m1=new MusicInstrument();
	m1.instrumentId=101;
	m1.instrumentName="Tabla";
	m1.type="Percussion";
	m1.material="Wood";
	m1.originCountry="India";
	m1.weight=5;
	m1.price=15000;
	m1.electric=false;

	r1.musicInstrument=m1;


	Rhythms r2=new Rhythms();
	r2.rhythmId=2;
	r2.rhythmName="Rock Beat";
	r2.genre="Rock";
	r2.origin="USA";
	r2.tempo=120;
	r2.composer="John Lennon";
	r2.duration=4.0;
	r2.popularity=10;

	MusicInstrument m2=new MusicInstrument();
	m2.instrumentId=102;
	m2.instrumentName="Drums";
	m2.type="Percussion";
	m2.material="Metal";
	m2.originCountry="USA";
	m2.weight=20;
	m2.price=50000;
	m2.electric=false;

	r2.musicInstrument=m2;


	Rhythms r3=new Rhythms();
	r3.rhythmId=3;
	r3.rhythmName="Jazz Flow";
	r3.genre="Jazz";
	r3.origin="USA";
	r3.tempo=100;
	r3.composer="Miles Davis";
	r3.duration=6.2;
	r3.popularity=8;

	MusicInstrument m3=new MusicInstrument();
	m3.instrumentId=103;
	m3.instrumentName="Saxophone";
	m3.type="Wind";
	m3.material="Brass";
	m3.originCountry="France";
	m3.weight=6;
	m3.price=30000;
	m3.electric=false;

	r3.musicInstrument=m3;


	Rhythms r4=new Rhythms();
	r4.rhythmId=4;
	r4.rhythmName="Pop Groove";
	r4.genre="Pop";
	r4.origin="UK";
	r4.tempo=110;
	r4.composer="Ed Sheeran";
	r4.duration=3.8;
	r4.popularity=9;

	MusicInstrument m4=new MusicInstrument();
	m4.instrumentId=104;
	m4.instrumentName="Keyboard";
	m4.type="Electronic";
	m4.material="Plastic";
	m4.originCountry="Japan";
	m4.weight=8;
	m4.price=25000;
	m4.electric=true;

	r4.musicInstrument=m4;


	Rhythms r5=new Rhythms();
	r5.rhythmId=5;
	r5.rhythmName="Folk Rhythm";
	r5.genre="Folk";
	r5.origin="India";
	r5.tempo=95;
	r5.composer="Traditional";
	r5.duration=4.5;
	r5.popularity=7;

	MusicInstrument m5=new MusicInstrument();
	m5.instrumentId=105;
	m5.instrumentName="Flute";
	m5.type="Wind";
	m5.material="Bamboo";
	m5.originCountry="India";
	m5.weight=1;
	m5.price=5000;
	m5.electric=false;

	r5.musicInstrument=m5;
	
		Rhythms r6=new Rhythms();
	r6.rhythmId=6;
	r6.rhythmName="HipHop Beat";
	r6.genre="HipHop";
	r6.origin="USA";
	r6.tempo=130;
	r6.composer="Dr Dre";
	r6.duration=4.2;
	r6.popularity=9;

	MusicInstrument m6=new MusicInstrument();
	m6.instrumentId=106;
	m6.instrumentName="DJ Mixer";
	m6.type="Electronic";
	m6.material="Metal";
	m6.originCountry="USA";
	m6.weight=7;
	m6.price=40000;
	m6.electric=true;

	r6.musicInstrument=m6;


	Rhythms r7=new Rhythms();
	r7.rhythmId=7;
	r7.rhythmName="Reggae Flow";
	r7.genre="Reggae";
	r7.origin="Jamaica";
	r7.tempo=85;
	r7.composer="Bob Marley";
	r7.duration=5.0;
	r7.popularity=8;

	MusicInstrument m7=new MusicInstrument();
	m7.instrumentId=107;
	m7.instrumentName="Bass Guitar";
	m7.type="String";
	m7.material="Wood";
	m7.originCountry="USA";
	m7.weight=6;
	m7.price=35000;
	m7.electric=true;

	r7.musicInstrument=m7;


	Rhythms r8=new Rhythms();
	r8.rhythmId=8;
	r8.rhythmName="Latin Beat";
	r8.genre="Latin";
	r8.origin="Brazil";
	r8.tempo=115;
	r8.composer="Carlos Santana";
	r8.duration=4.3;
	r8.popularity=9;

	MusicInstrument m8=new MusicInstrument();
	m8.instrumentId=108;
	m8.instrumentName="Conga";
	m8.type="Percussion";
	m8.material="Wood";
	m8.originCountry="Cuba";
	m8.weight=9;
	m8.price=20000;
	m8.electric=false;

	r8.musicInstrument=m8;


	Rhythms r9=new Rhythms();
	r9.rhythmId=9;
	r9.rhythmName="Electronic Beat";
	r9.genre="EDM";
	r9.origin="Netherlands";
	r9.tempo=128;
	r9.composer="Martin Garrix";
	r9.duration=3.9;
	r9.popularity=10;

	MusicInstrument m9=new MusicInstrument();
	m9.instrumentId=109;
	m9.instrumentName="Synthesizer";
	m9.type="Electronic";
	m9.material="Plastic";
	m9.originCountry="Japan";
	m9.weight=5;
	m9.price=45000;
	m9.electric=true;

	r9.musicInstrument=m9;


	Rhythms r10=new Rhythms();
	r10.rhythmId=10;
	r10.rhythmName="Blues Groove";
	r10.genre="Blues";
	r10.origin="USA";
	r10.tempo=80;
	r10.composer="B.B King";
	r10.duration=5.8;
	r10.popularity=8;

	MusicInstrument m10=new MusicInstrument();
	m10.instrumentId=110;
	m10.instrumentName="Electric Guitar";
	m10.type="String";
	m10.material="Wood";
	m10.originCountry="USA";
	m10.weight=7;
	m10.price=60000;
	m10.electric=true;

	r10.musicInstrument=m10;


	Rhythms r11=new Rhythms();
	r11.rhythmId=11;
	r11.rhythmName="Carnatic Beat";
	r11.genre="Classical";
	r11.origin="India";
	r11.tempo=92;
	r11.composer="Tyagaraja";
	r11.duration=6.0;
	r11.popularity=8;

	MusicInstrument m11=new MusicInstrument();
	m11.instrumentId=111;
	m11.instrumentName="Mridangam";
	m11.type="Percussion";
	m11.material="Wood";
	m11.originCountry="India";
	m11.weight=8;
	m11.price=18000;
	m11.electric=false;

	r11.musicInstrument=m11;


	Rhythms r12=new Rhythms();
	r12.rhythmId=12;
	r12.rhythmName="Sufi Rhythm";
	r12.genre="Sufi";
	r12.origin="India";
	r12.tempo=88;
	r12.composer="A R Rahman";
	r12.duration=5.1;
	r12.popularity=9;

	MusicInstrument m12=new MusicInstrument();
	m12.instrumentId=112;
	m12.instrumentName="Harmonium";
	m12.type="Keyboard";
	m12.material="Wood";
	m12.originCountry="India";
	m12.weight=6;
	m12.price=12000;
	m12.electric=false;

	r12.musicInstrument=m12;


	Rhythms r13=new Rhythms();
	r13.rhythmId=13;
	r13.rhythmName="Disco Beat";
	r13.genre="Disco";
	r13.origin="USA";
	r13.tempo=122;
	r13.composer="Bee Gees";
	r13.duration=4.0;
	r13.popularity=9;

	MusicInstrument m13=new MusicInstrument();
	m13.instrumentId=113;
	m13.instrumentName="Drum Machine";
	m13.type="Electronic";
	m13.material="Plastic";
	m13.originCountry="Japan";
	m13.weight=4;
	m13.price=30000;
	m13.electric=true;

	r13.musicInstrument=m13;


	Rhythms r14=new Rhythms();
	r14.rhythmId=14;
	r14.rhythmName="Country Rhythm";
	r14.genre="Country";
	r14.origin="USA";
	r14.tempo=95;
	r14.composer="Johnny Cash";
	r14.duration=4.7;
	r14.popularity=7;

	MusicInstrument m14=new MusicInstrument();
	m14.instrumentId=114;
	m14.instrumentName="Banjo";
	m14.type="String";
	m14.material="Wood";
	m14.originCountry="USA";
	m14.weight=5;
	m14.price=22000;
	m14.electric=false;

	r14.musicInstrument=m14;


	Rhythms r15=new Rhythms();
	r15.rhythmId=15;
	r15.rhythmName="Fusion Beat";
	r15.genre="Fusion";
	r15.origin="India";
	r15.tempo=105;
	r15.composer="Shankar Mahadevan";
	r15.duration=5.3;
	r15.popularity=9;

	MusicInstrument m15=new MusicInstrument();
	m15.instrumentId=115;
	m15.instrumentName="Violin";
	m15.type="String";
	m15.material="Wood";
	m15.originCountry="Italy";
	m15.weight=2;
	m15.price=28000;
	m15.electric=false;

	r15.musicInstrument=m15;
	
		Rhythms r16=new Rhythms();
	r16.rhythmId=16;
	r16.rhythmName="Metal Beat";
	r16.genre="Metal";
	r16.origin="USA";
	r16.tempo=140;
	r16.composer="Metallica";
	r16.duration=4.6;
	r16.popularity=9;

	MusicInstrument m16=new MusicInstrument();
	m16.instrumentId=116;
	m16.instrumentName="Electric Guitar";
	m16.type="String";
	m16.material="Wood";
	m16.originCountry="USA";
	m16.weight=7;
	m16.price=65000;
	m16.electric=true;

	r16.musicInstrument=m16;


	Rhythms r17=new Rhythms();
	r17.rhythmId=17;
	r17.rhythmName="Trap Beat";
	r17.genre="Trap";
	r17.origin="USA";
	r17.tempo=150;
	r17.composer="Metro Boomin";
	r17.duration=3.8;
	r17.popularity=10;

	MusicInstrument m17=new MusicInstrument();
	m17.instrumentId=117;
	m17.instrumentName="Drum Pad";
	m17.type="Electronic";
	m17.material="Plastic";
	m17.originCountry="USA";
	m17.weight=4;
	m17.price=25000;
	m17.electric=true;

	r17.musicInstrument=m17;


	Rhythms r18=new Rhythms();
	r18.rhythmId=18;
	r18.rhythmName="Afro Beat";
	r18.genre="Afro";
	r18.origin="Nigeria";
	r18.tempo=110;
	r18.composer="Fela Kuti";
	r18.duration=5.4;
	r18.popularity=8;

	MusicInstrument m18=new MusicInstrument();
	m18.instrumentId=118;
	m18.instrumentName="Talking Drum";
	m18.type="Percussion";
	m18.material="Wood";
	m18.originCountry="Nigeria";
	m18.weight=6;
	m18.price=18000;
	m18.electric=false;

	r18.musicInstrument=m18;


	Rhythms r19=new Rhythms();
	r19.rhythmId=19;
	r19.rhythmName="Opera Rhythm";
	r19.genre="Opera";
	r19.origin="Italy";
	r19.tempo=75;
	r19.composer="Giuseppe Verdi";
	r19.duration=6.5;
	r19.popularity=7;

	MusicInstrument m19=new MusicInstrument();
	m19.instrumentId=119;
	m19.instrumentName="Grand Piano";
	m19.type="Keyboard";
	m19.material="Wood";
	m19.originCountry="Italy";
	m19.weight=300;
	m19.price=200000;
	m19.electric=false;

	r19.musicInstrument=m19;


	Rhythms r20=new Rhythms();
	r20.rhythmId=20;
	r20.rhythmName="Techno Beat";
	r20.genre="Techno";
	r20.origin="Germany";
	r20.tempo=128;
	r20.composer="Paul Kalkbrenner";
	r20.duration=4.1;
	r20.popularity=9;

	MusicInstrument m20=new MusicInstrument();
	m20.instrumentId=120;
	m20.instrumentName="Synth Pad";
	m20.type="Electronic";
	m20.material="Plastic";
	m20.originCountry="Germany";
	m20.weight=3;
	m20.price=40000;
	m20.electric=true;

	r20.musicInstrument=m20;
	
	r1.getMusicInstrumentDetails();
r2.getMusicInstrumentDetails();
r3.getMusicInstrumentDetails();
r4.getMusicInstrumentDetails();
r5.getMusicInstrumentDetails();
r6.getMusicInstrumentDetails();
r7.getMusicInstrumentDetails();
r8.getMusicInstrumentDetails();
r9.getMusicInstrumentDetails();
r10.getMusicInstrumentDetails();
r11.getMusicInstrumentDetails();
r12.getMusicInstrumentDetails();
r13.getMusicInstrumentDetails();
r14.getMusicInstrumentDetails();
r15.getMusicInstrumentDetails();
r16.getMusicInstrumentDetails();
r17.getMusicInstrumentDetails();
r18.getMusicInstrumentDetails();
r19.getMusicInstrumentDetails();
r20.getMusicInstrumentDetails();
	}
}
