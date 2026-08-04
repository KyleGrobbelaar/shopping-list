CREATE TABLE shoppinglist_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    cost BIGINT NOT NULL,
    acquired BOOLEAN NOT NULL DEFAULT FALSE,
);