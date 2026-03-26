package online_exam_system.assessment;

import online_exam_system.assessment.ExamService.*;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExamService service = new ExamServiceImpl();

        while (true) {
            System.out.println("\n1.Admin\n2.User\n3.Exit");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.println("1.Add\n2.Update\n3.View");
                    int a = sc.nextInt(); sc.nextLine();

                    if (a == 1) service.addQuestion();
                    else if (a == 2) service.updateQuestion();
                    else if (a == 3) service.viewQuestions();
                    break;

                case 2:
                    System.out.println("1.Register\n2.Exam");
                    int u = sc.nextInt(); sc.nextLine();

                    if (u == 1) service.register();
                    else if (u == 2) service.giveExam();
                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}