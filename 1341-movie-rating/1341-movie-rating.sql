# Write your MySQL query statement below
(
    select name as results from MovieRating m
    join Users u 
    on m.user_id = u.user_id
    group by u.user_id
    order by count(*) desc,
    name limit 1 
)
union all 
(
   select m.title as results 
   from MovieRating r
   join Movies m 
   on r.movie_id = m.movie_id
   where r.created_at between '2020-2-1' and '2020-2-29'
   group by m.movie_id, m.title
   order by avg(r.rating) desc, m.title
   limit 1
);

