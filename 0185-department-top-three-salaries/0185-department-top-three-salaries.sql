# Write your MySQL query statement below
select d.name as Department, 
    e.name as Employee, 
    e.salary as Salary
from Employee e
join Department d
on e.departmentId = d.id
left join Employee e2
on e.departmentId = e2.departmentId
and e2.salary > e.salary
group by d.name, e.name, e.salary
having count(distinct e2.salary) < 3
order by salary desc;