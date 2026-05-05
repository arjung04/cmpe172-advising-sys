INSERT OR IGNORE INTO users (user_id, name, email, password, role)
VALUES
  (1, 'Alice Advisor', 'alice@sjsu.edu', 'pass', 'advisor'),
  (2, 'Bob Student',   'bob@sjsu.edu',   'pass', 'student');

INSERT OR IGNORE INTO advisors (advisor_id, user_id, department)
VALUES (1, 1, 'Computer Science');

INSERT OR IGNORE INTO students (student_id, user_id, major)
VALUES (1, 2, 'Computer Science');

INSERT OR IGNORE INTO services (service_id, name, description, duration_min)
VALUES
  (1, 'Degree Planning',     'Review degree requirements and map remaining courses', 30),
  (2, 'Course Registration', 'Help selecting courses for next semester',             30),
  (3, 'Career Advising',     'Resume review and career path discussion',             45);

INSERT OR IGNORE INTO availability_slots (slot_id, advisor_id, start_time, end_time, is_available)
VALUES
  (1, 1, '2026-04-01 09:00', '2026-04-01 09:30', 1),
  (2, 1, '2026-04-01 10:00', '2026-04-01 10:30', 1),
  (3, 1, '2026-04-01 11:00', '2026-04-01 11:30', 1),
  (4, 1, '2026-04-02 09:00', '2026-04-02 09:30', 1),
  (5, 1, '2026-04-02 14:00', '2026-04-02 14:30', 1);
