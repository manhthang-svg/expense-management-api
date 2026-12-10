ALTER TABLE expense_categories
    ADD COLUMN transaction_type VARCHAR(10) NOT NULL DEFAULT 'EXPENSE' AFTER color;

ALTER TABLE expenses
    ADD COLUMN transaction_type VARCHAR(10) NOT NULL DEFAULT 'EXPENSE' AFTER amount;

INSERT INTO expense_categories (name, icon, color, transaction_type) VALUES
    ('Lương', '💼', '#2F855A', 'INCOME'),
    ('Thưởng', '🎁', '#0F8B8D', 'INCOME'),
    ('Freelance', '💻', '#3978C5', 'INCOME'),
    ('Quà tặng', '✨', '#8B5CF6', 'INCOME'),
    ('Thu khác', '＋', '#4A7C59', 'INCOME');

CREATE INDEX idx_expenses_type_date ON expenses(transaction_type, expense_date);
CREATE INDEX idx_expense_categories_type ON expense_categories(transaction_type, deleted, name);
