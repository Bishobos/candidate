package stuffz;

public class Candidate {
    private final String name;
    private final String party;
    private int numberOfVotes;

    public Candidate(String name, String party, int numberOfVotes){
        this.name = name;
        this.party = party;
        this.numberOfVotes = numberOfVotes;
    }

    public String getName(){return this.name;}
    public String getParty(){return this.party;}
    public int getNumberOfVotes(){return this.numberOfVotes;}
    public void setNumberOfVotes(int newVotes){this.numberOfVotes = newVotes;}

    @Override
    public String toString(){return "Name: " +  this.name + " party: " + this.party + " has: " + this.numberOfVotes + " votes" ;}
}
