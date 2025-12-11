-- Insert default admin user (password: admin123)
INSERT INTO users (id, username, email, password, first_name, last_name, enabled, created_at) VALUES
(1, 'admin', 'admin@library.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'Admin', 'User', true, CURRENT_TIMESTAMP);

-- Insert admin roles
INSERT INTO user_roles (user_id, role) VALUES
(1, 'ROLE_ADMIN'),
(1, 'ROLE_USER');

-- Insert default librarian user (password: librarian123)
INSERT INTO users (id, username, email, password, first_name, last_name, enabled, created_at) VALUES
(2, 'librarian', 'librarian@library.com', '$2a$10$zO5fYY0Hx8I.3R.eDYL3UeP0KvFc1E8MQCXqOOqVGqNOE4xFnC0mi', 'John', 'Librarian', true, CURRENT_TIMESTAMP);

-- Insert librarian roles
INSERT INTO user_roles (user_id, role) VALUES
(2, 'ROLE_LIBRARIAN'),
(2, 'ROLE_USER');

ALTER TABLE users ALTER COLUMN id RESTART with 3;