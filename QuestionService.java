import java.util.*;

public class QuestionService {
    Question[] questions = new Question[5];
    Scanner sc = new Scanner(System.in);
   

    public QuestionService(){

        questions[0]= new Question( 1,"Capital of INDIA ?","Rajasthan", "Bharatpur","Jaipur","Delhi","Delhi");
        questions[1]= new Question(2,"When GST Is Started","2014","2015","2017","2023","2017");
        questions[2]= new Question(3,"What is value of 1213+1234", "2447","4564","1234","1324","2447");
        questions[3]= new Question(4,"Which one is not a part of oops","variable","Inheritance","Polymorphism","Overloading","variable");
        questions[4]= new Question(5,"Size of Integer","8","4","16","2","4");

    }
public void playQuiz(){
    int score = 0;
    for(int i = 0;i<questions.length;i++){
        System.out.println("Q. "+questions[i].getQuestion());
        System.out.println("A. "+questions[i].getOp1());
        System.out.println("B. "+questions[i].getOp2());
        System.out.println("C. "+questions[i].getOp3());
        System.out.println("D. "+questions[i].getOp4());
        System.out.println("Enter Your Answer");
        String ans = sc.nextLine();
        if(ans.equalsIgnoreCase(questions[i].getAns())){
            score++;
        }
        System.out.println("Your Score is "+score);


    }
}
        

}
