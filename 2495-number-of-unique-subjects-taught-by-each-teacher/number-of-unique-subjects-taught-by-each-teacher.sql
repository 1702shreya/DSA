# Write your MySQL query statement below
Select teacher_id ,Count(DISTINCT subject_id) As cnt
from Teacher
group by teacher_id;