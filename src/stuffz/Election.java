package stuffz;

import java.util.ArrayList;

public class Election {
    ArrayList<Candidate> candidates = new ArrayList<>();

    public void addNewCandiate(String name, String party, int votes){
        candidates.add(new Candidate(name, party, votes));
    }

    public int getTotalVotes(){
        int votes = 0;
        for(Candidate candidate: candidates){
            votes += candidate.getNumberOfVotes();
        }
        return votes;
    }

    public ArrayList<Candidate> getCandidatesFromParty(String party){
        ArrayList<Candidate> result = new ArrayList<>();

        for(Candidate candidate: this.candidates){
            if(candidate.getParty().equalsIgnoreCase(party)){
                result.add(candidate);
            }
        }
        return result;
    }
}
