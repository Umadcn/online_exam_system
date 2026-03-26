package online_exam_system.assessment.ExamService;

import online_exam_system.assessment.ExamDao.*;
import online_exam_system.assessment.ExamEntity.*;

import java.util.*;

public class ExamServiceImpl implements ExamService {

    Scanner sc = new Scanner(System.in);
    ExamDao dao = new ExamDaoImpl();

    public void addQuestion() {
        Question q = new Question();

        System.out.println("Enter Question:");
        q.setQuestionText(sc.nextLine());

        System.out.println("A:");
        q.setOptionA(sc.nextLine());

        System.out.println("B:");
        q.setOptionB(sc.nextLine());

        System.out.println("C:");
        q.setOptionC(sc.nextLine());

        System.out.println("D:");
        q.setOptionD(sc.nextLine());

        System.out.println("Correct Answer:");
        q.setCorrectAnswer(sc.nextLine());

        dao.addQuestion(q);
    }

    public void updateQuestion() {
        System.out.println("Enter ID:");
        int id = sc.nextInt(); sc.nextLine();

        System.out.println("New Question:");
        String q = sc.nextLine();

        dao.updateQuestion(id, q);
    }

    public void viewQuestions() {
        dao.getAllQuestions().forEach(q ->
            System.out.println(q.getQuestionId() + " " + q.getQuestionText())
        );
    }

    public void register() {
        Member m = new Member();

        System.out.println("Name:");
        m.setName(sc.nextLine());

        System.out.println("Email:");
        m.setEmail(sc.nextLine());

        dao.registerUser(m);
    }

    public void giveExam() {
        List<Question> list = dao.getAllQuestions();
        int score = 0;

        for (Question q : list) {
            System.out.println("\n" + q.getQuestionText());
            System.out.println("A " + q.getOptionA());
            System.out.println("B " + q.getOptionB());
            System.out.println("C " + q.getOptionC());
            System.out.println("D " + q.getOptionD());

            System.out.print("Answer: ");
            String ans = sc.nextLine();

            if (ans.equalsIgnoreCase(q.getCorrectAnswer())) {
                score++;
            }
        }

        System.out.println("Score: " + score);
    }
}