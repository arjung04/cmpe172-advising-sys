CREATE TABLE IF NOT EXISTS users (
    user_id   INTEGER PRIMARY KEY AUTOINCREMENT,
    name      TEXT    NOT NULL,
    email     TEXT    NOT NULL UNIQUE,
    password  TEXT    NOT NULL,
    role      TEXT    NOT NULL CHECK(role IN ('student','advisor','admin'))
);

CREATE TABLE IF NOT EXISTS students (
    student_id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id    INTEGER NOT NULL UNIQUE REFERENCES users(user_id),
    major      TEXT
);

CREATE TABLE IF NOT EXISTS advisors (
    advisor_id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id    INTEGER NOT NULL UNIQUE REFERENCES users(user_id),
    department TEXT
);

CREATE TABLE IF NOT EXISTS services (
    service_id   INTEGER PRIMARY KEY AUTOINCREMENT,
    name         TEXT    NOT NULL,
    description  TEXT,
    duration_min INTEGER NOT NULL DEFAULT 30
);

CREATE TABLE IF NOT EXISTS availability_slots (
    slot_id      INTEGER PRIMARY KEY AUTOINCREMENT,
    advisor_id   INTEGER NOT NULL REFERENCES advisors(advisor_id),
    start_time   TEXT    NOT NULL,
    end_time     TEXT    NOT NULL,
    is_available INTEGER NOT NULL DEFAULT 1
);

CREATE TABLE IF NOT EXISTS appointments (
    appointment_id INTEGER PRIMARY KEY AUTOINCREMENT,
    student_id     INTEGER NOT NULL REFERENCES students(student_id),
    slot_id        INTEGER NOT NULL UNIQUE REFERENCES availability_slots(slot_id),
    service_id     INTEGER NOT NULL REFERENCES services(service_id),
    status         TEXT    NOT NULL DEFAULT 'confirmed',
    booked_at      TEXT    NOT NULL DEFAULT (datetime('now'))
);
