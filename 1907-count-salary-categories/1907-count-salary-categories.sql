# Write your MySQL query statement below
select c.category, count(a.account_id) as accounts_count
from (
    select 'Low Salary' as category
    union all
    select 'Average Salary'
    union all
    select 'High Salary'
) c
left join Accounts a
on case 
        when income < 20000 then 'Low Salary'
        when income between 20000 and 50000 then 'Average Salary'
        else 'High Salary'
    end = c.category
group by c.category;
