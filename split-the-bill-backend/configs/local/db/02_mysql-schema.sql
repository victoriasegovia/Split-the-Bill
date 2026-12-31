-- Schema and indexes. Runs after 01_mysql-database.sql.

CREATE TABLE group_app (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    group_id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    INDEX idx_users_group_id (group_id),
    CONSTRAINT fk_users_group FOREIGN KEY (group_id) REFERENCES group_app (id)
);

CREATE TABLE expenses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    group_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    total_amount DOUBLE NOT NULL,
    payer_id BIGINT NOT NULL,
    INDEX idx_expenses_group_id (group_id),
    INDEX idx_expenses_payer_id (payer_id),
    CONSTRAINT fk_expenses_group FOREIGN KEY (group_id) REFERENCES group_app (id),
    CONSTRAINT fk_expenses_payer FOREIGN KEY (payer_id) REFERENCES users (id)
);
