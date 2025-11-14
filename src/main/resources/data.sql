-- Users
INSERT INTO users (name, email) VALUES
('Admin User', 'admin@example.com'),
('John Doe', 'john@example.com');

-- Categories
INSERT INTO categories (name, description) VALUES
('Billing', 'All billing and invoice related FAQs'),
('Account Setup', 'User onboarding and setup questions');

-- Tags
INSERT INTO tags (name) VALUES
('Invoice'),
('Refund'),
('Password'),
('Login');

-- Sample FAQs
INSERT INTO faqs (question, answer, category_id, created_by, updated_by)
VALUES
('How do I download my invoice?', 'Go to Billing → Invoices', 1, 1, 1),
('How to reset my password?', 'Click Forgot Password on login page.', 2, 2, 2);

-- FAQ Tags mapping
INSERT INTO faq_tags (faq_id, tag_id) VALUES
(1, 1), -- Invoice
(1, 2), -- Refund
(2, 3); -- Password
