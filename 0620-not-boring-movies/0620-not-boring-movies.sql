# Write your MySQL query statement below
select * from Cinema 
having description != 'boring' and id % 2 != 0 
order by rating desc;