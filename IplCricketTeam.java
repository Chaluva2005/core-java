class IplCricketTeam
{
    String name;
    String captain;
    static int playerCount = 11;
    String coach;
    String owner;
    String jersey;

    public CricketTeam(String name, String captain, String coach, String owner, String jersey)
    {
        this.name = name;
        this.captain = captain;
        this.coach = coach;
        this.owner = owner;
        this.jersey = jersey;
    }

    public void showTeamInfo()
    {
        System.out.println("Team Name:"+teamName);
		System.out.println("Captain Name:"+captainName);
		System.out.println("No Of Players:"+noOfPlayers);
		System.out.println("Coach Name:"+coachName);
		System.out.println("Owner Name:"+ownerName);
		System.out.println("Jersey Colour:"+jerseyColour);
		System.out.println("---------------------------");   
    }
