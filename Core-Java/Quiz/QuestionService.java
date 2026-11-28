import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String[] userSelection=new String[5];
    QuestionService() {
        this.questions[0] = new Question(1, "What is the size of a byte in Java?", "1 byte", "2 bytes", "4 bytes",
                "8 bytes", "1");
        this.questions[1] = new Question(2, "What is the size of a char in Java?", "1 byte", "2 bytes", "4 bytes",
                "8 bytes", "2");
        this.questions[2] = new Question(3, "What is the size of an int in Java?", "2 bytes", "4 bytes", "8 bytes",
                "16 bytes", "4");
        this.questions[3] = new Question(4, "What is the size of a long in Java?", "4 bytes", "8 bytes", "12 bytes",
                "16 bytes", "8");
        this.questions[4] = new Question(5, "What is the size of a double in Java?", "4 bytes", "8 bytes", "16 bytes",
                "32 bytes", "8");
    }
int i=0;
    public void playQuiz() {
        for (Question q : questions) {
            System.out.println("Question: "+q.getId()+" "+q.getQuestion());
            System.out.println("opt1: "+q.getOpt1());
            System.out.println("opt2: "+q.getOpt2());
            System.out.println("opt3: "+q.getOpt3());
            System.out.println("opt4: "+q.getOpt4());
            System.out.print("Enter your option: ");
            Scanner sc=new Scanner(System.in);
            userSelection[i++]=sc.nextLine();
            

        }
        System.out.println("Your Score is: "+calculateScore());
    }
    public int calculateScore(){
        int count=0;

        for(int i=0;i<5;i++){
            if(userSelection[i].equals(questions[i].getAnswer())){
                count++;
            }
        }
        return count;
    }
}
