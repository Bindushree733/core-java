class IplExecutor{

	public static void main(String[] args){

	Ipl ipl1=new Ipl();
	ipl1.iplId=1;
	ipl1.teamName="Royal Challengers Bangalore";
	ipl1.homeGround="Chinnaswamy Stadium";
	ipl1.trophies=0;
	ipl1.captain="Faf du Plessis";
	ipl1.coach="Andy Flower";
	ipl1.teamValue=9000000;
	ipl1.ranking=4;

	Player player1=new Player();
	player1.playerId=101;
	player1.playerName="Virat Kohli";
	player1.role="Batsman";
	player1.nationality="India";
	player1.jerseyNumber=18;
	player1.matches=237;
	player1.runs=7263;
	player1.strikeRate=130.2;

	ipl1.player=player1;


	Ipl ipl2=new Ipl();
	ipl2.iplId=2;
	ipl2.teamName="Mumbai Indians";
	ipl2.homeGround="Wankhede Stadium";
	ipl2.trophies=5;
	ipl2.captain="Hardik Pandya";
	ipl2.coach="Mark Boucher";
	ipl2.teamValue=9500000;
	ipl2.ranking=2;

	Player player2=new Player();
	player2.playerId=102;
	player2.playerName="Rohit Sharma";
	player2.role="Batsman";
	player2.nationality="India";
	player2.jerseyNumber=45;
	player2.matches=243;
	player2.runs=6211;
	player2.strikeRate=129.5;

	ipl2.player=player2;


	Ipl ipl3=new Ipl();
	ipl3.iplId=3;
	ipl3.teamName="Chennai Super Kings";
	ipl3.homeGround="Chepauk Stadium";
	ipl3.trophies=5;
	ipl3.captain="MS Dhoni";
	ipl3.coach="Stephen Fleming";
	ipl3.teamValue=9200000;
	ipl3.ranking=1;

	Player player3=new Player();
	player3.playerId=103;
	player3.playerName="MS Dhoni";
	player3.role="Wicket Keeper";
	player3.nationality="India";
	player3.jerseyNumber=7;
	player3.matches=250;
	player3.runs=5082;
	player3.strikeRate=135.4;

	ipl3.player=player3;


	Ipl ipl4=new Ipl();
	ipl4.iplId=4;
	ipl4.teamName="Kolkata Knight Riders";
	ipl4.homeGround="Eden Gardens";
	ipl4.trophies=2;
	ipl4.captain="Shreyas Iyer";
	ipl4.coach="Chandrakant Pandit";
	ipl4.teamValue=8000000;
	ipl4.ranking=3;

	Player player4=new Player();
	player4.playerId=104;
	player4.playerName="Andre Russell";
	player4.role="All Rounder";
	player4.nationality="West Indies";
	player4.jerseyNumber=12;
	player4.matches=112;
	player4.runs=2262;
	player4.strikeRate=174.0;

	ipl4.player=player4;


	Ipl ipl5=new Ipl();
	ipl5.iplId=5;
	ipl5.teamName="Delhi Capitals";
	ipl5.homeGround="Arun Jaitley Stadium";
	ipl5.trophies=0;
	ipl5.captain="Rishabh Pant";
	ipl5.coach="Ricky Ponting";
	ipl5.teamValue=7800000;
	ipl5.ranking=5;

	Player player5=new Player();
	player5.playerId=105;
	player5.playerName="Rishabh Pant";
	player5.role="Wicket Keeper";
	player5.nationality="India";
	player5.jerseyNumber=17;
	player5.matches=98;
	player5.runs=2838;
	player5.strikeRate=147.3;

	ipl5.player=player5;
	
		Ipl ipl6=new Ipl();
	ipl6.iplId=6;
	ipl6.teamName="Sunrisers Hyderabad";
	ipl6.homeGround="Rajiv Gandhi Stadium";
	ipl6.trophies=1;
	ipl6.captain="Pat Cummins";
	ipl6.coach="Daniel Vettori";
	ipl6.teamValue=7200000;
	ipl6.ranking=6;

	Player player6=new Player();
	player6.playerId=106;
	player6.playerName="David Warner";
	player6.role="Batsman";
	player6.nationality="Australia";
	player6.jerseyNumber=31;
	player6.matches=176;
	player6.runs=6397;
	player6.strikeRate=139.9;

	ipl6.player=player6;


	Ipl ipl7=new Ipl();
	ipl7.iplId=7;
	ipl7.teamName="Punjab Kings";
	ipl7.homeGround="Mohali Stadium";
	ipl7.trophies=0;
	ipl7.captain="Shikhar Dhawan";
	ipl7.coach="Trevor Bayliss";
	ipl7.teamValue=7000000;
	ipl7.ranking=7;

	Player player7=new Player();
	player7.playerId=107;
	player7.playerName="Shikhar Dhawan";
	player7.role="Batsman";
	player7.nationality="India";
	player7.jerseyNumber=25;
	player7.matches=217;
	player7.runs=6617;
	player7.strikeRate=127.2;

	ipl7.player=player7;


	Ipl ipl8=new Ipl();
	ipl8.iplId=8;
	ipl8.teamName="Rajasthan Royals";
	ipl8.homeGround="Sawai Mansingh Stadium";
	ipl8.trophies=1;
	ipl8.captain="Sanju Samson";
	ipl8.coach="Kumar Sangakkara";
	ipl8.teamValue=7400000;
	ipl8.ranking=4;

	Player player8=new Player();
	player8.playerId=108;
	player8.playerName="Jos Buttler";
	player8.role="Wicket Keeper";
	player8.nationality="England";
	player8.jerseyNumber=63;
	player8.matches=96;
	player8.runs=3223;
	player8.strikeRate=148.8;

	ipl8.player=player8;


	Ipl ipl9=new Ipl();
	ipl9.iplId=9;
	ipl9.teamName="Lucknow Super Giants";
	ipl9.homeGround="Ekana Stadium";
	ipl9.trophies=0;
	ipl9.captain="KL Rahul";
	ipl9.coach="Justin Langer";
	ipl9.teamValue=7600000;
	ipl9.ranking=3;

	Player player9=new Player();
	player9.playerId=109;
	player9.playerName="KL Rahul";
	player9.role="Batsman";
	player9.nationality="India";
	player9.jerseyNumber=1;
	player9.matches=118;
	player9.runs=4163;
	player9.strikeRate=134.6;

	ipl9.player=player9;


	Ipl ipl10=new Ipl();
	ipl10.iplId=10;
	ipl10.teamName="Gujarat Titans";
	ipl10.homeGround="Narendra Modi Stadium";
	ipl10.trophies=1;
	ipl10.captain="Shubman Gill";
	ipl10.coach="Ashish Nehra";
	ipl10.teamValue=7700000;
	ipl10.ranking=2;

	Player player10=new Player();
	player10.playerId=110;
	player10.playerName="Shubman Gill";
	player10.role="Batsman";
	player10.nationality="India";
	player10.jerseyNumber=77;
	player10.matches=91;
	player10.runs=2790;
	player10.strikeRate=135.7;

	ipl10.player=player10;


	Ipl ipl11=new Ipl();
	ipl11.iplId=11;
	ipl11.teamName="Royal Challengers Bangalore";
	ipl11.homeGround="Chinnaswamy Stadium";
	ipl11.trophies=0;
	ipl11.captain="Faf du Plessis";
	ipl11.coach="Andy Flower";
	ipl11.teamValue=9000000;
	ipl11.ranking=4;

	Player player11=new Player();
	player11.playerId=111;
	player11.playerName="Glenn Maxwell";
	player11.role="All Rounder";
	player11.nationality="Australia";
	player11.jerseyNumber=32;
	player11.matches=124;
	player11.runs=2719;
	player11.strikeRate=154.8;

	ipl11.player=player11;


	Ipl ipl12=new Ipl();
	ipl12.iplId=12;
	ipl12.teamName="Mumbai Indians";
	ipl12.homeGround="Wankhede Stadium";
	ipl12.trophies=5;
	ipl12.captain="Hardik Pandya";
	ipl12.coach="Mark Boucher";
	ipl12.teamValue=9500000;
	ipl12.ranking=2;

	Player player12=new Player();
	player12.playerId=112;
	player12.playerName="Jasprit Bumrah";
	player12.role="Bowler";
	player12.nationality="India";
	player12.jerseyNumber=93;
	player12.matches=133;
	player12.runs=70;
	player12.strikeRate=80.2;

	ipl12.player=player12;


	Ipl ipl13=new Ipl();
	ipl13.iplId=13;
	ipl13.teamName="Chennai Super Kings";
	ipl13.homeGround="Chepauk Stadium";
	ipl13.trophies=5;
	ipl13.captain="MS Dhoni";
	ipl13.coach="Stephen Fleming";
	ipl13.teamValue=9200000;
	ipl13.ranking=1;

	Player player13=new Player();
	player13.playerId=113;
	player13.playerName="Ravindra Jadeja";
	player13.role="All Rounder";
	player13.nationality="India";
	player13.jerseyNumber=8;
	player13.matches=226;
	player13.runs=2692;
	player13.strikeRate=127.6;

	ipl13.player=player13;


	Ipl ipl14=new Ipl();
	ipl14.iplId=14;
	ipl14.teamName="Kolkata Knight Riders";
	ipl14.homeGround="Eden Gardens";
	ipl14.trophies=2;
	ipl14.captain="Shreyas Iyer";
	ipl14.coach="Chandrakant Pandit";
	ipl14.teamValue=8000000;
	ipl14.ranking=3;

	Player player14=new Player();
	player14.playerId=114;
	player14.playerName="Sunil Narine";
	player14.role="All Rounder";
	player14.nationality="West Indies";
	player14.jerseyNumber=74;
	player14.matches=168;
	player14.runs=1046;
	player14.strikeRate=165.2;

	ipl14.player=player14;


	Ipl ipl15=new Ipl();
	ipl15.iplId=15;
	ipl15.teamName="Delhi Capitals";
	ipl15.homeGround="Arun Jaitley Stadium";
	ipl15.trophies=0;
	ipl15.captain="Rishabh Pant";
	ipl15.coach="Ricky Ponting";
	ipl15.teamValue=7800000;
	ipl15.ranking=5;

	Player player15=new Player();
	player15.playerId=115;
	player15.playerName="Axar Patel";
	player15.role="All Rounder";
	player15.nationality="India";
	player15.jerseyNumber=20;
	player15.matches=150;
	player15.runs=1295;
	player15.strikeRate=130.4;

	ipl15.player=player15;
	
		Ipl ipl16=new Ipl();
	ipl16.iplId=16;
	ipl16.teamName="Sunrisers Hyderabad";
	ipl16.homeGround="Rajiv Gandhi Stadium";
	ipl16.trophies=1;
	ipl16.captain="Pat Cummins";
	ipl16.coach="Daniel Vettori";
	ipl16.teamValue=7200000;
	ipl16.ranking=6;

	Player player16=new Player();
	player16.playerId=116;
	player16.playerName="Bhuvneshwar Kumar";
	player16.role="Bowler";
	player16.nationality="India";
	player16.jerseyNumber=15;
	player16.matches=160;
	player16.runs=300;
	player16.strikeRate=110.5;

	ipl16.player=player16;


	Ipl ipl17=new Ipl();
	ipl17.iplId=17;
	ipl17.teamName="Punjab Kings";
	ipl17.homeGround="Mohali Stadium";
	ipl17.trophies=0;
	ipl17.captain="Shikhar Dhawan";
	ipl17.coach="Trevor Bayliss";
	ipl17.teamValue=7000000;
	ipl17.ranking=7;

	Player player17=new Player();
	player17.playerId=117;
	player17.playerName="Liam Livingstone";
	player17.role="All Rounder";
	player17.nationality="England";
	player17.jerseyNumber=23;
	player17.matches=39;
	player17.runs=939;
	player17.strikeRate=165.8;

	ipl17.player=player17;


	Ipl ipl18=new Ipl();
	ipl18.iplId=18;
	ipl18.teamName="Rajasthan Royals";
	ipl18.homeGround="Sawai Mansingh Stadium";
	ipl18.trophies=1;
	ipl18.captain="Sanju Samson";
	ipl18.coach="Kumar Sangakkara";
	ipl18.teamValue=7400000;
	ipl18.ranking=4;

	Player player18=new Player();
	player18.playerId=118;
	player18.playerName="Yuzvendra Chahal";
	player18.role="Bowler";
	player18.nationality="India";
	player18.jerseyNumber=3;
	player18.matches=145;
	player18.runs=37;
	player18.strikeRate=70.0;

	ipl18.player=player18;


	Ipl ipl19=new Ipl();
	ipl19.iplId=19;
	ipl19.teamName="Lucknow Super Giants";
	ipl19.homeGround="Ekana Stadium";
	ipl19.trophies=0;
	ipl19.captain="KL Rahul";
	ipl19.coach="Justin Langer";
	ipl19.teamValue=7600000;
	ipl19.ranking=3;

	Player player19=new Player();
	player19.playerId=119;
	player19.playerName="Marcus Stoinis";
	player19.role="All Rounder";
	player19.nationality="Australia";
	player19.jerseyNumber=17;
	player19.matches=96;
	player19.runs=1866;
	player19.strikeRate=145.6;

	ipl19.player=player19;


	Ipl ipl20=new Ipl();
	ipl20.iplId=20;
	ipl20.teamName="Gujarat Titans";
	ipl20.homeGround="Narendra Modi Stadium";
	ipl20.trophies=1;
	ipl20.captain="Shubman Gill";
	ipl20.coach="Ashish Nehra";
	ipl20.teamValue=7700000;
	ipl20.ranking=2;

	Player player20=new Player();
	player20.playerId=120;
	player20.playerName="Rashid Khan";
	player20.role="Bowler";
	player20.nationality="Afghanistan";
	player20.jerseyNumber=19;
	player20.matches=109;
	player20.runs=412;
	player20.strikeRate=150.0;

	ipl20.player=player20;
	
	ipl1.getPlayerDetails();
ipl2.getPlayerDetails();
ipl3.getPlayerDetails();
ipl4.getPlayerDetails();
ipl5.getPlayerDetails();
ipl6.getPlayerDetails();
ipl7.getPlayerDetails();
ipl8.getPlayerDetails();
ipl9.getPlayerDetails();
ipl10.getPlayerDetails();
ipl11.getPlayerDetails();
ipl12.getPlayerDetails();
ipl13.getPlayerDetails();
ipl14.getPlayerDetails();
ipl15.getPlayerDetails();
ipl16.getPlayerDetails();
ipl17.getPlayerDetails();
ipl18.getPlayerDetails();
ipl19.getPlayerDetails();
ipl20.getPlayerDetails();
}
}