import java.util.Scanner;
public class PartyAffiliation
{
    // Declare variables
    // String party

    // User prompt
    // OUTPUT "Enter your party affiliation (D, R, or I): "
    // INPUT party

    // Conditionals
    // IF party == "D" THEN
    // OUTPUT "You get a Democratic Donkey."
    // ELSE IF party == "R" THEN
    // OUTPUT "You get a Republican Elephant."
    // ELSE IF party == "I" THEN
    // OUTPUT "You get an Independent Man."
    // ELSE
    // OUTPUT "Invalid entry. You must enter D, R, or I, not " + party
    // END IF

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter your party affiliation(Democrat = D, Republican = R, Independent = I): ");
        String party = in.nextLine();

        if(party.equalsIgnoreCase("D"))
        {
            System.out.println("You get a Democratic Donkey.");
        }
        else if (party.equalsIgnoreCase("R"))
        {
            System.out.println("You get a Republican Elephant.");
        }
        else if (party.equalsIgnoreCase("I"))
        {
            System.out.println("You get an Independent Person.");
        }
        else
        {
            System.out.println("You get an Other."); 
        }


    }
}