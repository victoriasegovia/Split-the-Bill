-- Sample data for a fresh local database. Runs after 02_mysql-schema.sql.

INSERT INTO group_app (id, name) VALUES
    (1, 'Trip to the Canary Islands'),
    (2, 'Christmas dinner'),
    (3, 'Marta''s birthday');

INSERT INTO users (id, group_id, name) VALUES
    (1, 2, 'Marta'),
    (2, 3, 'Marta'),
    (3, 3, 'Umberto'),
    (4, 3, 'Antonio');

INSERT INTO expenses (id, group_id, title, total_amount, payer_id) VALUES
    (1, 2, 'Coffee in the main square', 2.50, 1),
    (2, 3, 'Socarrat', 33.50, 2),
    (3, 3, 'Surfing the turists', 50.50, 3);
