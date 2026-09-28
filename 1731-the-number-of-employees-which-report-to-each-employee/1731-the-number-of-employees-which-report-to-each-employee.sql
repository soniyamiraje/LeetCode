# Write your MySQL query statement below
select e.reports_to as employee_id,
e2.name, 
count(e.employee_id) as reports_count,
round(avg(e.age), 0) as average_age
from Employees e
join Employees e2
on e.reports_to = e2.employee_id
where e.reports_to is not null
group by e.reports_to, e2.name
order by employee_id;