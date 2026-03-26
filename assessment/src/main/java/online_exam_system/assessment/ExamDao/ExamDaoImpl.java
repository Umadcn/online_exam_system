package online_exam_system.assessment.ExamDao;

import online_exam_system.assessment.ExamEntity.*;
import online_exam_system.assessment.ExamUtil.DBConnection;

import java.sql.*;
import java.util.*;

public class ExamDaoImpl implements ExamDao {

	public void addQuestion(Question q) {
		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO question(questionText, optionA, optionB, optionC, optionD, correctAnswer) VALUES(?,?,?,?,?,?)");

			ps.setString(1, q.getQuestionText());
			ps.setString(2, q.getOptionA());
			ps.setString(3, q.getOptionB());
			ps.setString(4, q.getOptionC());
			ps.setString(5, q.getOptionD());
			ps.setString(6, q.getCorrectAnswer());

			ps.executeUpdate();
			System.out.println("Question Added!");

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void updateQuestion(int id, String newQuestion) {
		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement("UPDATE question SET questionText=? WHERE questionId=?");

			ps.setString(1, newQuestion);
			ps.setInt(2, id);
			ps.executeUpdate();

			System.out.println("Updated!");

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public List<Question> getAllQuestions() {
		List<Question> list = new ArrayList<>();

		try (Connection con = DBConnection.getConnection()) {
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("SELECT * FROM question");

			while (rs.next()) {
				Question q = new Question();
				q.setQuestionId(rs.getInt("questionId"));
				q.setQuestionText(rs.getString("questionText"));
				q.setOptionA(rs.getString("optionA"));
				q.setOptionB(rs.getString("optionB"));
				q.setOptionC(rs.getString("optionC"));
				q.setOptionD(rs.getString("optionD"));
				q.setCorrectAnswer(rs.getString("correctAnswer"));

				list.add(q);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public void registerUser(Member m) {
		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement("INSERT INTO member(name, email) VALUES(?,?)");

			ps.setString(1, m.getName());
			ps.setString(2, m.getEmail());
			ps.executeUpdate();

			System.out.println("User Registered!");

		} catch (Exception e) {
			System.out.println(e);
		}
	}
}