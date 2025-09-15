package com.codersarcade.trainer_feedback.dao;

import com.codersarcade.trainer_feedback.model.Feedback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
@Repository
public class FeedbackDao {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    // SQL to insert a new feedback record
    private static final String INSERT_FEEDBACK_SQL =
        "INSERT INTO feedback (topics, concepts, interaction, delivery, overall_rating, trainer_name, submitted_by) VALUES (?, ?, ?, ?, ?, ?, ?)";

    // SQL to get all feedback records
    private static final String SELECT_ALL_FEEDBACK_SQL =
        "SELECT * FROM feedback";

    // Save feedback to the database
    public int saveFeedback(Feedback feedback) {
        return jdbcTemplate.update(INSERT_FEEDBACK_SQL,
                feedback.getTopics(),
                feedback.getConcepts(),
                feedback.getInteraction(),
                feedback.getDelivery(),
                feedback.getOverallRating(),
                feedback.getTrainerName(),
                feedback.getSubmittedBy()
        );

    }

    // Retrieve all feedback (if needed)
    public List<Feedback> getAllFeedback() {
        return jdbcTemplate.query(SELECT_ALL_FEEDBACK_SQL, new FeedbackRowMapper());
    }

    // RowMapper to map a row in the result set to a Feedback object
    private static class FeedbackRowMapper implements RowMapper<Feedback> {
        @Override
        public Feedback mapRow(ResultSet rs, int rowNum) throws SQLException {
            Feedback feedback = new Feedback();
            feedback.setTopics(rs.getInt("topics"));
            feedback.setConcepts(rs.getInt("concepts"));
            feedback.setInteraction(rs.getInt("interaction"));
            feedback.setDelivery(rs.getInt("delivery"));
            feedback.setTrainerName(rs.getString("trainer_name"));
            feedback.setSubmittedBy(rs.getString("submitted_by"));
            // Set overallRating explicitly if needed, or let it compute via setters
            // Here we assume the overall_rating column holds the same computed value.
            return feedback;
        }
    }
}
