ALTER TABLE expense_categories
    ADD COLUMN monthly_budget DECIMAL(15, 2) NULL AFTER transaction_type;
