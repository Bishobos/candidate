package stuffz;

import java.util.ArrayList;

public class ElectionTest {
    public static void main(String[] args){
        Election my_election = new Election();
        my_election.addNewCandiate("bob", "whatever", 2);
        my_election.addNewCandiate("bodil", "whatever", 3);
        my_election.addNewCandiate("john", "whoever", 4);
        my_election.addNewCandiate("kurt", "whoever", 8);
        System.out.println(my_election.getTotalVotes());

        System.out.println(my_election.getCandidatesFromParty("whatever"));
        ArrayList<Candidate> canidatesFromWhatever = my_election.getCandidatesFromParty("whatever");
        for (Candidate candidate: canidatesFromWhatever){
            System.out.println(candidate);

        }

    }
}
