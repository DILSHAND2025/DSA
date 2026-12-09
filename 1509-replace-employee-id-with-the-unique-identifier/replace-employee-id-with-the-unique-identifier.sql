# Write your MySQL query statement below
SELECT en.unique_id , e.name 
from Employees e left join EmployeeUNI en
on e.id = en.id;