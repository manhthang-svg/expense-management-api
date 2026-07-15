CREATE TABLE expense_categories (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    icon VARCHAR(16) NOT NULL DEFAULT '✨',
    color VARCHAR(7) NOT NULL DEFAULT '#1F6B45',
    deleted BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    PRIMARY KEY (id)
);

INSERT INTO expense_categories (id, name, icon, color) VALUES
    (1, 'Ăn uống', '🍜', '#E5753D'),
    (2, 'Di chuyển', '🛵', '#3978C5'),
    (3, 'Mua sắm', '🛍️', '#A855A1'),
    (4, 'Hóa đơn', '🧾', '#D49A25'),
    (5, 'Sức khỏe', '💊', '#D94A5B'),
    (6, 'Giải trí', '🎬', '#7459C8'),
    (7, 'Khác', '✨', '#1F6B45');

ALTER TABLE expenses ADD COLUMN category_id BIGINT NULL;

UPDATE expenses SET category_id = CASE category
    WHEN 'FOOD' THEN 1
    WHEN 'TRANSPORT' THEN 2
    WHEN 'SHOPPING' THEN 3
    WHEN 'BILLS' THEN 4
    WHEN 'HEALTH' THEN 5
    WHEN 'ENTERTAINMENT' THEN 6
    ELSE 7
END;

ALTER TABLE expenses
    MODIFY category_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_expenses_category FOREIGN KEY (category_id) REFERENCES expense_categories(id),
    DROP COLUMN category;

CREATE INDEX idx_expense_categories_active ON expense_categories(deleted, name);
