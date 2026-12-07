USE sakila;

-- 1. List all actors with first_name = 'NICK'.
SELECT * FROM actor WHERE first_name = 'NICK';

-- 2. Find films with rental_rate > 4.99.
SELECT * FROM film WHERE rental_rate > 4.99;

-- 3. Customers from store_id = 1.
SELECT * FROM customer WHERE store_id = 1;

-- 4. Films with length < 60 minutes.
SELECT * FROM film WHERE length < 60;

-- 5. Payments greater than 5.
SELECT * FROM payment WHERE amount > 5;

-- 6. Actors with last_name = 'SMITH'.
SELECT * FROM actor WHERE last_name = 'SMITH';

-- 7. Films with rating = 'PG'.
SELECT * FROM film WHERE rating = 'PG';

-- 8. Customers active = 1.
SELECT * FROM customer WHERE active = 1;

-- 9. Films with replacement_cost >= 20.
SELECT * FROM film WHERE replacement_cost >= 20;

-- 10. Rentals before '2005-06-01'.
SELECT * FROM rental WHERE rental_date < '2005-06-01';

-- 11. Staff with store_id = 2.
SELECT * FROM staff WHERE store_id = 2;

-- 12. Films with rental_duration = 7.
SELECT * FROM film WHERE rental_duration = 7;

-- 13. Customers with last_name = 'DAVIS'.
SELECT * FROM customer WHERE last_name = 'DAVIS';

-- 14. Films where length > 120.
SELECT * FROM film WHERE length > 120;

-- 15. Payments less than 2.
SELECT * FROM payment WHERE amount < 2;

-- 16. Films with rating 'PG' AND rental_rate = 2.99.
SELECT * FROM film WHERE rating = 'PG' AND rental_rate = 2.99;

-- 17. Customers from store 1 AND active = 1.
SELECT * FROM customer WHERE store_id = 1 AND active = 1;

-- 18. Films longer than 100 AND replacement_cost > 20.
SELECT * FROM film WHERE length > 100 AND replacement_cost > 20;

-- 19. Payments > 5 AND staff_id = 1.
SELECT * FROM payment WHERE amount > 5 AND staff_id = 1;

-- 20. Actors first_name = 'JOHN' AND last_name = 'DOE'.
SELECT * FROM actor WHERE first_name = 'JOHN' AND last_name = 'DOE';

-- 21. List films rated 'PG' AND length between 90 and 120 minutes, ordered by length
SELECT * FROM film WHERE rating = 'PG' AND length BETWEEN 90 AND 120 ORDER BY length;

-- 22. Find customers from store 1 OR store 2 whose last name starts with 'S', ordered alphabetically.
SELECT * FROM customer WHERE store_id IN (1, 2) AND last_name LIKE 'S%' ORDER BY last_name;

-- 23. List films NOT rated 'R' and rental_rate greater than 2.99.
SELECT * FROM film WHERE rating <> 'R' AND rental_rate > 2.99;

-- 24. Show rentals where return_date IS NULL, ordered by rental_date descending.
SELECT * FROM rental WHERE return_date IS NULL ORDER BY rental_date DESC;

-- 25. Find actors whose first_name starts with 'A' AND last_name ends with 'N'.
SELECT * FROM actor WHERE first_name LIKE 'A%' AND last_name LIKE '%N';

-- 26. List payments between 2 and 5 AND staff_id = 1, ordered by amount descending.
SELECT * FROM payment WHERE amount BETWEEN 2 AND 5 AND staff_id = 1 ORDER BY amount DESC;

-- 27. Show first 5 films rated 'PG' OR 'G', ordered by title.
SELECT * FROM film WHERE rating IN ('PG', 'G') ORDER BY title LIMIT 5;

-- 28. Find customers whose email contains 'gmail' AND active = 1.
SELECT * FROM customer WHERE email LIKE '%gmail%' AND active = 1;

-- 29. List 10 longest films that are NOT rated 'NC-17'.
SELECT * FROM film WHERE rating <> 'NC-17' ORDER BY length DESC LIMIT 10;

-- 30. Show payments greater than 7 OR less than 1, ordered by amount.
SELECT * FROM payment WHERE amount > 7 OR amount < 1 ORDER BY amount;

-- 31. Films rated 'PG' OR 'G'.
SELECT * FROM film WHERE rating IN ('PG', 'G');

-- 32. Customers from store 1 OR store 2.
SELECT * FROM customer WHERE store_id IN (1, 2);

-- 33. Payments amount 0.99 OR 2.99.
SELECT * FROM payment WHERE amount IN (0.99, 2.99);

-- 34. List films rated 'PG-13' AND rental_rate between 2.99 and 4.99, ordered by rental_rate descending.
SELECT * FROM film WHERE rating = 'PG-13' AND rental_rate BETWEEN 2.99 AND 4.99 ORDER BY rental_rate DESC;

-- 35. Find customers whose first name starts with 'M' OR last name starts with 'D', ordered by first name.
SELECT * FROM customer WHERE first_name LIKE 'M%' OR last_name LIKE 'D%' ORDER BY first_name;

-- 36. Show films NOT rated 'G' AND length greater than 100 minutes, limit 8 results.
SELECT * FROM film WHERE rating <> 'G' AND length > 100 LIMIT 8;

-- 37. List rentals where return_date IS NULL AND rental_date after '2005-06-15'.
SELECT * FROM rental WHERE return_date IS NULL AND rental_date > '2005-06-15';

-- 38. Find actors whose last name ends with 'SON' OR starts with 'B', ordered by last name descending.
SELECT * FROM actor WHERE last_name LIKE '%SON' OR last_name LIKE 'B%' ORDER BY last_name DESC;

-- 39. Show payments greater than 5 AND not made by staff_id = 2.
SELECT * FROM payment WHERE amount > 5 AND staff_id <> 2;

-- 40. List films with replacement_cost between 15 and 25 AND rating IN ('PG','R').
SELECT * FROM film WHERE replacement_cost BETWEEN 15 AND 25 AND rating IN ('PG', 'R');

-- 41. Display top 7 shortest films that are NOT rated 'NC-17'.
SELECT * FROM film WHERE rating <> 'NC-17' ORDER BY length ASC LIMIT 7;

-- 42. Find customers whose email ends with '.org' AND active = 0.
SELECT * FROM customer WHERE email LIKE '%.org' AND active = 0;

-- 43. Show films whose title contains 'LOVE' OR 'ACTION', ordered alphabetically.
SELECT * FROM film WHERE title LIKE '%LOVE%' OR title LIKE '%ACTION%' ORDER BY title;

-- 44. List payments between 1 and 3 OR greater than 8, ordered by amount descending.
SELECT * FROM payment WHERE amount BETWEEN 1 AND 3 OR amount > 8 ORDER BY amount DESC;

-- 45. Find first 5 actors whose first name has exactly 5 letters AND starts with 'A'.
SELECT * FROM actor WHERE first_name LIKE 'A____' LIMIT 5;

-- 46. Films NOT rated 'R'.
SELECT * FROM film WHERE rating <> 'R';

-- 47. Customers NOT active.
SELECT * FROM customer WHERE active = 0;

-- 48. Films NOT between 60 and 120 minutes.
SELECT * FROM film WHERE length NOT BETWEEN 60 AND 120;

-- 49. List films rated 'R' AND length between 80 and 140 minutes, ordered by title descending.
SELECT * FROM film WHERE rating = 'R' AND length BETWEEN 80 AND 140 ORDER BY title DESC;

-- 50. Find customers whose last name contains 'ER' AND store_id = 2, ordered by last_name.
SELECT * FROM customer WHERE last_name LIKE '%ER%' AND store_id = 2 ORDER BY last_name;

-- 51. Show payments made by staff_id 1 OR amount greater than 9, ordered by payment_date descending.
SELECT * FROM payment WHERE staff_id = 1 OR amount > 9 ORDER BY payment_date DESC;

-- 52. List films NOT in rating ('G','PG') AND rental_duration greater than 5 days.
SELECT * FROM film WHERE rating NOT IN ('G', 'PG') AND rental_duration > 5;

-- 53. Find rentals where return_date IS NOT NULL AND rental_date between '2005-05-25' and '2005-06-05'.
SELECT * FROM rental WHERE return_date IS NOT NULL AND rental_date BETWEEN '2005-05-25' AND '2005-06-05';

-- 54. Display top 6 most expensive films (replacement_cost) that have length greater than 100 minutes.
SELECT * FROM film WHERE length > 100 ORDER BY replacement_cost DESC LIMIT 6;

-- 55. List first 8 customers whose first name starts with 'J' OR last name ends with 'EZ', ordered by first_name.
SELECT * FROM customer WHERE first_name LIKE 'J%' OR last_name LIKE '%EZ' ORDER BY first_name LIMIT 8;

-- 56. Customers with NULL email.
SELECT * FROM customer WHERE email IS NULL;

-- 57. Rentals not yet returned.
SELECT * FROM rental WHERE return_date IS NULL;

-- 58. Addresses with NULL address2.
SELECT * FROM address WHERE address2 IS NULL;

-- 59. List films whose title starts with 'T' AND length greater than 90 minutes OR rental_rate less than 1.99, ordered by rental_rate ascending, show first 7 records.
SELECT * FROM film WHERE (title LIKE 'T%' AND length > 90) OR rental_rate < 1.99 ORDER BY rental_rate ASC LIMIT 7;

-- 60. Display customers whose email contains '.net' AND active = 1 AND NOT from store_id = 2, ordered by customer_id descending.
SELECT * FROM customer WHERE email LIKE '%.net%' AND active = 1 AND store_id <> 2 ORDER BY customer_id DESC;

-- 61. Actors whose first_name starts with 'A'.
SELECT * FROM actor WHERE first_name LIKE 'A%';

-- 62. Actors whose last_name ends with 'SON'.
SELECT * FROM actor WHERE last_name LIKE '%SON';

-- 63. Films containing 'LOVE' in title.
SELECT * FROM film WHERE title LIKE '%LOVE%';

-- 64. Customers whose first_name has exactly 4 letters.
SELECT * FROM customer WHERE first_name LIKE '____';

-- 61. Find actors whose first name starts with 'A' and has exactly 5 letters.
SELECT * FROM actor WHERE first_name LIKE 'A____';

-- 62. List actors whose last name ends with 'N' and has exactly 4 letters.
SELECT * FROM actor WHERE last_name LIKE '___N';

-- 63. Find customers whose first name contains 'ER' anywhere.
SELECT * FROM customer WHERE first_name LIKE '%ER%';

-- 64. Show films whose title starts with 'S' and ends with 'E'.
SELECT * FROM film WHERE title LIKE 'S%E';

-- 65. Find actors whose first name has 'A' as second letter.
SELECT * FROM actor WHERE first_name LIKE '_A%';

-- 66. List customers whose last name starts with 'B' and has exactly 6 characters.
SELECT * FROM customer WHERE last_name LIKE 'B_____';

-- 67. Find films whose title contains exactly 3 letters before 'ING'.
SELECT * FROM film WHERE title LIKE '___ING%';

-- 68. Display actors whose last name contains 'SON' but does not start with 'J'.
SELECT * FROM actor WHERE last_name LIKE '%SON%' AND last_name NOT LIKE 'J%';

-- 69. Find customers whose email starts with 'a' and ends with '.org'.
SELECT * FROM customer WHERE email LIKE 'a%.org';

-- 70. List films whose title has 'O' as the third character.
SELECT * FROM film WHERE title LIKE '__O%';

-- 71. Find actors whose first name ends with 'A' and has exactly 4 letters.
SELECT * FROM actor WHERE first_name LIKE '___A';

-- 72. Show customers whose last name contains 'LL' and has at least 6 characters.
SELECT * FROM customer WHERE last_name LIKE '%LL%' AND LENGTH(last_name) >= 6;

-- 73. Find films whose title starts with any two characters followed by 'AR'.
SELECT * FROM film WHERE title LIKE '__AR%';

-- 74. Display first 5 actors whose first name contains 'E' as fourth letter.
SELECT * FROM actor WHERE first_name LIKE '___E%' LIMIT 5;

-- 75. List films whose title starts with 'C', has exactly 5 characters before space, and then anything after.
SELECT * FROM film WHERE title LIKE 'C____ %';

-- 76. Payments between 2 and 4.
SELECT * FROM payment WHERE amount BETWEEN 2 AND 4;

-- 77. Films with rating IN ('PG','PG-13').
SELECT * FROM film WHERE rating IN ('PG', 'PG-13');

-- 78. Films length between 90 and 120.
SELECT * FROM film WHERE length BETWEEN 90 AND 120;

-- 79. List films rated 'PG-13' OR 'R' that have length between 95 and 130 minutes, ordered by length descending.
SELECT * FROM film WHERE rating IN ('PG-13', 'R') AND length BETWEEN 95 AND 130 ORDER BY length DESC;

-- 80. Find customers whose first name starts with 'K' AND last name contains 'AR', ordered by customer_id.
SELECT * FROM customer WHERE first_name LIKE 'K%' AND last_name LIKE '%AR%' ORDER BY customer_id;

-- 81. Show payments greater than 6 OR amount between 1 and 2, but NOT made by staff_id = 2.
SELECT * FROM payment WHERE (amount > 6 OR amount BETWEEN 1 AND 2) AND staff_id <> 2;

-- 82. Display rentals where return_date IS NULL OR rental_date between '2005-06-01' and '2005-06-10', ordered by rental_date descending, limit 10.
SELECT * FROM rental WHERE return_date IS NULL OR rental_date BETWEEN '2005-06-01' AND '2005-06-10' ORDER BY rental_date DESC LIMIT 10;

-- 83. List films whose title starts with 'B' and has 'E' as the third character, ordered alphabetically.
SELECT * FROM film WHERE title LIKE 'B_E%' ORDER BY title;

-- 84. Find customers whose email ends with '.com' AND active = 1 AND store_id IN (1,2), limit first 8 records.
SELECT * FROM customer WHERE email LIKE '%.com' AND active = 1 AND store_id IN (1, 2) LIMIT 8;

-- 85. Show top 5 longest films that are NOT rated 'G' AND rental_rate greater than 2.99.
SELECT * FROM film WHERE rating <> 'G' AND rental_rate > 2.99 ORDER BY length DESC LIMIT 5;

-- 86. List films ordered by title ascending.
SELECT * FROM film ORDER BY title ASC;

-- 87. Customers ordered by last_name descending.
SELECT * FROM customer ORDER BY last_name DESC;

-- 88. Payments ordered by amount descending.
SELECT * FROM payment ORDER BY amount DESC;

-- 89. List films rated 'PG' and length greater than 100 minutes, ordered by length descending.
SELECT * FROM film WHERE rating = 'PG' AND length > 100 ORDER BY length DESC;

-- 90. Find customers from store_id = 1 whose last name starts with 'C', ordered by last_name ascending.
SELECT * FROM customer WHERE store_id = 1 AND last_name LIKE 'C%' ORDER BY last_name ASC;

-- 91. Show payments between 2 and 6, ordered by amount descending and payment_date ascending.
SELECT * FROM payment WHERE amount BETWEEN 2 AND 6 ORDER BY amount DESC, payment_date ASC;

-- 92. Display rentals where return_date IS NOT NULL and rental_date after '2005-06-01', ordered by rental_date descending.
SELECT * FROM rental WHERE return_date IS NOT NULL AND rental_date > '2005-06-01' ORDER BY rental_date DESC;

-- 93. List actors whose first name contains 'E' but does not start with 'A', ordered by first_name.
SELECT * FROM actor WHERE first_name LIKE '%E%' AND first_name NOT LIKE 'A%' ORDER BY first_name;

-- 94. Find films with replacement_cost greater than 20 and rating IN ('R','PG-13'), ordered by replacement_cost descending.
SELECT * FROM film WHERE replacement_cost > 20 AND rating IN ('R', 'PG-13') ORDER BY replacement_cost DESC;

-- 95. Show customers whose email contains '.net' or '.org', ordered by customer_id descending.
SELECT * FROM customer WHERE email LIKE '%.net%' OR email LIKE '%.org%' ORDER BY customer_id DESC;

-- 96. First 5 actors.
SELECT * FROM actor LIMIT 5;

-- 97. Top 10 highest payments.
SELECT * FROM payment ORDER BY amount DESC LIMIT 10;

-- 98. First 3 films rated 'PG'.
SELECT * FROM film WHERE rating = 'PG' LIMIT 3;

-- 99. 5 shortest films.
SELECT * FROM film ORDER BY length ASC LIMIT 5;

-- 100. Latest 10 rentals.
SELECT * FROM rental ORDER BY rental_date DESC LIMIT 10;
