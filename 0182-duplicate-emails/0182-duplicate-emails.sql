# Write your MySQL query statement below
SELECT email as Email from Person
Group By email HAVING COUNT(*) > 1