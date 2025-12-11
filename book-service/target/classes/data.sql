-- Insert sample authors
INSERT INTO authors (id, first_name, last_name, biography) VALUES
(1, 'Victor', 'Hugo', 'Victor Hugo was a French poet, novelist, and dramatist of the Romantic movement.'),
(2, 'Albert', 'Camus', 'Albert Camus was a French philosopher, author, and journalist.'),
(3, 'Antoine', 'de Saint-Exupéry', 'Antoine de Saint-Exupéry was a French writer and aviator.');

-- Insert sample books
INSERT INTO books (id, title, isbn, description, published_date, available_copies, total_copies, author_id) VALUES
(1, 'Les Misérables', '978-2-07-040850-4', 'A French historical novel about the struggles of ex-convict Jean Valjean.', '1862-01-01', 3, 5, 1),
(2, 'Notre-Dame de Paris', '978-2-07-041239-6', 'A French Gothic novel set in medieval Paris.', '1831-01-14', 2, 3, 1),
(3, 'L''Étranger', '978-2-07-036024-8', 'A novel about an indifferent French Algerian.', '1942-06-01', 4, 4, 2),
(4, 'La Peste', '978-2-07-036042-2', 'A novel about a plague sweeping the French Algerian city of Oran.', '1947-06-10', 1, 2, 2),
(5, 'Le Petit Prince', '978-2-07-040850-5', 'A poetic tale about a young prince who visits various planets.', '1943-04-06', 5, 5, 3);

ALTER TABLE authors ALTER COLUMN id restart with 4;
ALTER TABLE books ALTER COLUMN id restart with 6;
