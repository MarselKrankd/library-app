-- Тестовые данные для подсистемы учета выдачи книг (вариант 27)
-- Хибернейт создаст схему сам (ddl-auto=update)

INSERT INTO author (full_name, biography)
SELECT 'Лев Толстой', 'Русский писатель XIX века, автор «Войны и мира».'
WHERE NOT EXISTS (SELECT 1 FROM author WHERE full_name = 'Лев Толстой');

INSERT INTO author (full_name, biography)
SELECT 'Фёдор Достоевский', 'Русский писатель, классик мировой литературы.'
WHERE NOT EXISTS (SELECT 1 FROM author WHERE full_name = 'Фёдор Достоевский');

INSERT INTO author (full_name, biography)
SELECT 'Михаил Булгаков', 'Русский писатель XX века, автор «Мастера и Маргариты».'
WHERE NOT EXISTS (SELECT 1 FROM author WHERE full_name = 'Михаил Булгаков');

INSERT INTO author (full_name, biography)
SELECT 'Антон Чехов', 'Русский писатель, драматург, врач.'
WHERE NOT EXISTS (SELECT 1 FROM author WHERE full_name = 'Антон Чехов');


INSERT INTO book (author_id, title, year_published, genre)
SELECT (SELECT id FROM author WHERE full_name = 'Лев Толстой'), 'Война и мир', 1869, 'Роман'
WHERE NOT EXISTS (SELECT 1 FROM book WHERE title = 'Война и мир');

INSERT INTO book (author_id, title, year_published, genre)
SELECT (SELECT id FROM author WHERE full_name = 'Лев Толстой'), 'Анна Каренина', 1877, 'Роман'
WHERE NOT EXISTS (SELECT 1 FROM book WHERE title = 'Анна Каренина');

INSERT INTO book (author_id, title, year_published, genre)
SELECT (SELECT id FROM author WHERE full_name = 'Фёдор Достоевский'), 'Преступление и наказание', 1866, 'Роман'
WHERE NOT EXISTS (SELECT 1 FROM book WHERE title = 'Преступление и наказание');

INSERT INTO book (author_id, title, year_published, genre)
SELECT (SELECT id FROM author WHERE full_name = 'Фёдор Достоевский'), 'Идиот', 1869, 'Роман'
WHERE NOT EXISTS (SELECT 1 FROM book WHERE title = 'Идиот');

INSERT INTO book (author_id, title, year_published, genre)
SELECT (SELECT id FROM author WHERE full_name = 'Михаил Булгаков'), 'Мастер и Маргарита', 1967, 'Роман'
WHERE NOT EXISTS (SELECT 1 FROM book WHERE title = 'Мастер и Маргарита');

INSERT INTO book (author_id, title, year_published, genre)
SELECT (SELECT id FROM author WHERE full_name = 'Антон Чехов'), 'Вишнёвый сад', 1903, 'Пьеса'
WHERE NOT EXISTS (SELECT 1 FROM book WHERE title = 'Вишнёвый сад');


INSERT INTO reader (full_name, address, phone)
SELECT 'Иванов Иван Иванович', 'г. Москва, ул. Ленина, д. 1', '+7-900-111-22-33'
WHERE NOT EXISTS (SELECT 1 FROM reader WHERE full_name = 'Иванов Иван Иванович');

INSERT INTO reader (full_name, address, phone)
SELECT 'Петров Пётр Петрович', 'г. Санкт-Петербург, Невский пр., д. 25', '+7-921-444-55-66'
WHERE NOT EXISTS (SELECT 1 FROM reader WHERE full_name = 'Петров Пётр Петрович');

INSERT INTO reader (full_name, address, phone)
SELECT 'Сидорова Анна Сергеевна', 'г. Казань, ул. Баумана, д. 10', '+7-960-777-88-99'
WHERE NOT EXISTS (SELECT 1 FROM reader WHERE full_name = 'Сидорова Анна Сергеевна');


INSERT INTO delivery (book_id, reader_id, date_input, date_output)
SELECT (SELECT id FROM book WHERE title = 'Война и мир'),
       (SELECT id FROM reader WHERE full_name = 'Иванов Иван Иванович'),
       DATE '2026-05-15', DATE '2026-06-15'
WHERE NOT EXISTS (
    SELECT 1 FROM delivery
    WHERE book_id = (SELECT id FROM book WHERE title = 'Война и мир')
      AND reader_id = (SELECT id FROM reader WHERE full_name = 'Иванов Иван Иванович')
);

INSERT INTO delivery (book_id, reader_id, date_input, date_output)
SELECT (SELECT id FROM book WHERE title = 'Преступление и наказание'),
       (SELECT id FROM reader WHERE full_name = 'Петров Пётр Петрович'),
       DATE '2026-05-20', DATE '2026-06-20'
WHERE NOT EXISTS (
    SELECT 1 FROM delivery
    WHERE book_id = (SELECT id FROM book WHERE title = 'Преступление и наказание')
      AND reader_id = (SELECT id FROM reader WHERE full_name = 'Петров Пётр Петрович')
);

INSERT INTO delivery (book_id, reader_id, date_input, date_output)
SELECT (SELECT id FROM book WHERE title = 'Мастер и Маргарита'),
       (SELECT id FROM reader WHERE full_name = 'Сидорова Анна Сергеевна'),
       DATE '2026-06-01', NULL
WHERE NOT EXISTS (
    SELECT 1 FROM delivery
    WHERE book_id = (SELECT id FROM book WHERE title = 'Мастер и Маргарита')
      AND reader_id = (SELECT id FROM reader WHERE full_name = 'Сидорова Анна Сергеевна')
);
