-- Insert sample members
INSERT INTO members (id, first_name, last_name, email, phone, address, membership_date, active, max_borrow_limit, current_borrow_count) VALUES
(1, 'Jean', 'Dupont', 'jean.dupont@email.com', '0612345678', '123 Rue de Paris, 75001 Paris', '2023-01-15', true, 5, 0),
(2, 'Marie', 'Martin', 'marie.martin@email.com', '0623456789', '456 Avenue des Champs, 75008 Paris', '2023-03-20', true, 5, 2),
(3, 'Pierre', 'Bernard', 'pierre.bernard@email.com', '0634567890', '789 Boulevard Haussmann, 75009 Paris', '2023-06-10', true, 5, 1),
(4, 'Sophie', 'Petit', 'sophie.petit@email.com', '0645678901', '321 Rue de Lyon, 69001 Lyon', '2023-08-05', false, 5, 0),
(5, 'Lucas', 'Robert', 'lucas.robert@email.com', '0656789012', '654 Avenue Jean Jaurès, 31000 Toulouse', '2024-01-10', true, 5, 0);

ALTER TABLE members ALTER column id RESTART WITH 6;