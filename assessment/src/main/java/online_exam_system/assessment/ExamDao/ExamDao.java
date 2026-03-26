package online_exam_system.assessment.ExamDao;

import online_exam_system.assessment.ExamEntity.*;

import java.util.List;

public interface ExamDao {
	void addQuestion(Question q);

	void updateQuestion(int id, String newQuestion);

	List<Question> getAllQuestions();

	void registerUser(Member m);
}