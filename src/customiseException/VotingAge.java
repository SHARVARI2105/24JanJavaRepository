package customiseException;

public class VotingAge {
    static void main(String[] args) {
        int age=12;
        int b=45;
        if(age>=18){
            System.out.println("Eligible for voting");
        } else{
            throw new InvalidAgeException("Not eligible for voting");
        }
    }


}
