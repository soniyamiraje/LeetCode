# Write your MySQL query statement below
select pr.product_id, 
    CASE
        WHEN t.latest_date IS NULL THEN 10
        ELSE p.new_price
    END as price
from  (select distinct product_id from Products) pr
left join (
    select product_id, max(change_date) as latest_date
    from products
    where change_date <= '2019-08-16'
    group by product_id
) t
on pr.product_id = t.product_id
left join Products p
on p.product_id = t.product_id
and p.change_date = t.latest_date;