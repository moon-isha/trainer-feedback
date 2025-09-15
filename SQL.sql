CREATE DATABASE trainer_feedback_db;
USE trainer_feedback_db;
CREATE TABLE feedback (
  id INT AUTO_INCREMENT PRIMARY KEY,
  topics INT NOT NULL,
  concepts INT NOT NULL,
  interaction INT NOT NULL,
  delivery INT NOT NULL,
  overall_rating DOUBLE NOT NULL
);

ALTER TABLE feedback
ADD COLUMN trainer_name VARCHAR(100),
ADD COLUMN submitted_by VARCHAR(100);

select * from feedback;