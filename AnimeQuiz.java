import java.util.Scanner;

public class AnimeQuiz {
    //Based from the Black Clover anime
    public static void main (String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        while (true) {
            System.out.println("1. Who has the 5 clover leaf Grimoire?");
            Choices("Yuno", "Asta", "Noelle");
            System.out.println("---------------------------------------");
            System.out.print("Enter your answer: ");
            char answer0 = input.next().charAt(0);
            
            System.out.println("\n2. Who among the three came from a noble family?");
            Choices("Noelle", "Vanessa", "Grey");
            System.out.println("---------------------------------------");
            System.out.print("Enter your answer: ");
            char answer1 = input.next().charAt(0);
            
            System.out.println("\n3. Who is does not belong to the Eight Shining Generals?");
            Choices("Mars", "Ladros", "Fana");
            System.out.println("---------------------------------------");
            System.out.print("Enter your answer: ");
            char answer2 = input.next().charAt(0);
            
            System.out.println("\n4. Who has a Cotton Magic?");
            Choices("Grey", "Charmy", "Finral");
            System.out.println("---------------------------------------");
            System.out.print("Enter your answer: ");
            char answer3 = input.next().charAt(0);
            
            System.out.println("\n5. Who always sits on Asta's hair?");
            Choices("Sylph", "Liebe", "Nero");
            System.out.println("---------------------------------------");
            System.out.print("Enter your answer: ");
            char answer4 = input.next().charAt(0);
            
            int score = Answer('B', answer0) + Answer('A', answer1) + Answer('C', answer2) + Answer('B', answer3) + Answer('C', answer4);
            System.out.print("\nYou got " + score + " out of 5.");
            break;
        }
        
    }
    
    public static void Choices (String a, String b, String c) {
        String[] choices = {
            "   A. " + a, 
            "   B. " + b,
            "   C. " + c,
        };
        System.out.println(choices[0]);
        System.out.println(choices[1]);
        System.out.println(choices[2]);
    }
    
    static int Answer (char correct, char answer){
        
        answer = Character.toUpperCase(answer);
        
        if (answer == correct) {
            return 1;
        }
        return 0;
    }
    
   
}