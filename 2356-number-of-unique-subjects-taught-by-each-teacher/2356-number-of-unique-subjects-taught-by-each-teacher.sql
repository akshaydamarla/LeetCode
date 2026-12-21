# Write your MySQL query statement below
SELECT teacher_id , Count(DISTINCT subject_id) as cnt from Teacher
Group BY teacher_id;