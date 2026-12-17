# Write your MySQL query statement below
with rankSalary as(
    select salary,
    dense_rank() over(order by salary desc) as salary_rank
    from Employee where salary is not null
)
select( 
   select distinct salary from rankSalary 
    where salary_rank=2
) as SecondHighestSalary 