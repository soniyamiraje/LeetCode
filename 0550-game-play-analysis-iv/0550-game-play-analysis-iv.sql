# Write your MySQL query statement below
select round(
    count(distinct a.player_id) / (select count(distinct player_id) from Activity), 2
) as fraction
from Activity a 
join (select player_id, min(event_date) as first_date from Activity group by player_id) t
on a.player_id = t.player_id
where datediff(a.event_date, t.first_date) = 1;