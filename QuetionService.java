import java.util.Scanner;

public class QuetionService {
    
    Quetions [] quetions = new Quetions[5];
    String selection[] = new String[5];

    public QuetionService(){
        quetions[0] = new Quetions(1, "Size of Int", "2", "6", "4", "8", "4");
        quetions[1] = new Quetions(2, "Size of double", "2", "6", "4", "8", "8");
        quetions[2] = new Quetions(3, "Size of char", "2", "6", "4", "8", "8");
        quetions[3] = new Quetions(4, "Size of long", "2", "6", "4", "8", "8");
        quetions[4] = new Quetions(5, "Size of boolean", "1", "2", "4", "8", "1");
    }

    public void PlayQuiz()
    {
        int i=0;
        for(Quetions q : quetions){
        System.out.println("Quetion Number: " +q.getId());
        System.out.println(q.getQuestion());
        System.out.println(q.getOpt1());
        System.out.println(q.getOpt2());
        System.out.println(q.getOpt3());
        System.out.println(q.getOpt4());
        Scanner sc = new Scanner(System.in);
        selection[i] = sc.nextLine();
        i++;
    }
    for(String s : selection){
        System.out.println(s);
    }
}

public void printScore(){
    int score = 0;

    for(int i=0; i<quetions.length; i++)
    {
        Quetions que = quetions[i];
        String actualAnswer  = que.getAnswer();

        String userAnswer = selection[i];

        if(actualAnswer.equals(userAnswer)) {
        score++;
        }
    }
    System.out.println("Your answers are ");
    System.out.println("Your score is: " + score);
}

}
