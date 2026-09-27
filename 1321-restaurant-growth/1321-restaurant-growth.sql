select c1.visited_on,
sum(c2.daily_amount) as amount,
round(sum(c2.daily_amount)/7, 2) as average_amount
from 
(
    select visited_on, sum(amount) as daily_amount
    from Customer
    group by visited_on
) c1
join 
(
    select visited_on, sum(amount) as daily_amount
    from Customer
    group by visited_on
) c2
on c2.visited_on between date_sub(c1.visited_on, interval 6 day)
and c1.visited_on
group by c1.visited_on
having count(c2.visited_on) = 7
order by c1.visited_on;