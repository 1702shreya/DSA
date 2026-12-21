# Write your MySQL query statement below
SELECT customer_number
FROM Orders
group by customer_number
ORDER BY COUNT(*) DESC
LIMIT 1;