-- Runs once, the first time the MySQL container starts with an empty volume.
-- The database and its user are created by MYSQL_DATABASE / MYSQL_USER,
-- and the scripts in this folder run against that database.

ALTER DATABASE CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
