-- College Management System - SQLite Database Schema
-- File: college_db.db

-- 1. Users Table
CREATE TABLE IF NOT EXISTS users (
    user_id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    role TEXT NOT NULL CHECK(role IN ('Admin', 'Student', 'Faculty')),
    email TEXT UNIQUE NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 2. Departments Table
CREATE TABLE IF NOT EXISTS departments (
    dept_id INTEGER PRIMARY KEY AUTOINCREMENT,
    dept_name TEXT NOT NULL UNIQUE
);

-- 3. Student Table
CREATE TABLE IF NOT EXISTS Student (
    student_id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER,
    roll_no TEXT UNIQUE NOT NULL,
    dept_id INTEGER,
    full_name TEXT NOT NULL,
    date_of_birth DATE,
    gender TEXT CHECK(gender IN ('Male', 'Female', 'Other')),
    contact_no TEXT,
    address TEXT,
    photo TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id) ON DELETE SET NULL
);

-- 4. Faculty Table
CREATE TABLE IF NOT EXISTS Faculty (
    faculty_id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER,
    dept_id INTEGER,
    full_name TEXT NOT NULL,
    designation TEXT,
    specialization TEXT,
    contact_no TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id) ON DELETE SET NULL
);

-- 5. Courses Table
CREATE TABLE IF NOT EXISTS Courses (
    course_id INTEGER PRIMARY KEY AUTOINCREMENT,
    course_name TEXT NOT NULL,
    course_code TEXT UNIQUE NOT NULL,
    dept_id INTEGER,
    faculty_id INTEGER,
    credits INTEGER DEFAULT 3,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id) ON DELETE SET NULL,
    FOREIGN KEY (faculty_id) REFERENCES Faculty(faculty_id) ON DELETE SET NULL
);

-- 6. Enrollment Table
CREATE TABLE IF NOT EXISTS Enrollment (
    enrollment_id INTEGER PRIMARY KEY AUTOINCREMENT,
    student_id INTEGER,
    course_id INTEGER,
    semester TEXT,
    enrollment_date DATE DEFAULT (DATE('now')),
    status TEXT DEFAULT 'Active' CHECK(status IN ('Active', 'Completed', 'Dropped')),
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE
);

-- 7. Attendance Table
CREATE TABLE IF NOT EXISTS Attendance (
    attendance_id INTEGER PRIMARY KEY AUTOINCREMENT,
    student_id INTEGER,
    course_id INTEGER,
    attendance_date DATE DEFAULT (DATE('now')),
    status TEXT DEFAULT 'Present' CHECK(status IN ('Present', 'Absent', 'Late')),
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE
);

-- 8. Marks Table
CREATE TABLE IF NOT EXISTS Marks (
    mark_id INTEGER PRIMARY KEY AUTOINCREMENT,
    student_id INTEGER,
    course_id INTEGER,
    exam_type TEXT,
    marks_obtained REAL,
    total_marks REAL,
    grade TEXT,
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE
);

-- 9. Timetable Table
CREATE TABLE IF NOT EXISTS Timetable (
    timetable_id INTEGER PRIMARY KEY AUTOINCREMENT,
    course_id INTEGER,
    faculty_id INTEGER,
    day_of_week TEXT CHECK(day_of_week IN ('Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday')),
    start_time TIME,
    end_time TIME,
    room_no TEXT,
    FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE,
    FOREIGN KEY (faculty_id) REFERENCES Faculty(faculty_id) ON DELETE SET NULL
);

-- 10. Student_Request Table
CREATE TABLE IF NOT EXISTS Student_Request (
    request_id INTEGER PRIMARY KEY AUTOINCREMENT,
    student_id INTEGER NULL,
    request_type TEXT DEFAULT 'Registration' CHECK(request_type IN ('Registration', 'Leave', 'Certificate', 'Other')),
    name TEXT,
    email TEXT,
    phone TEXT,
    branch TEXT,
    year TEXT,
    password TEXT,
    description TEXT,
    request_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    status TEXT DEFAULT 'Pending' CHECK(status IN ('Pending', 'Approved', 'Rejected')),
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE
);

-- 11. Exam_Registration Table
CREATE TABLE IF NOT EXISTS Exam_Registration (
    registration_id INTEGER PRIMARY KEY AUTOINCREMENT,
    student_id INTEGER,
    course_id INTEGER,
    exam_session TEXT,
    registration_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    payment_status TEXT DEFAULT 'Unpaid' CHECK(payment_status IN ('Paid', 'Unpaid')),
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES Courses(course_id) ON DELETE CASCADE
);

-- Initial Admin Account (Ignore if exists)
INSERT OR IGNORE INTO users (username, password, role, email) 
VALUES ('admin', 'admin123', 'Admin', 'admin@college.edu');

-- Sample Test Data
INSERT OR IGNORE INTO departments (dept_id, dept_name) VALUES (1, 'Computer Science');

-- Sample Student (student1 / student123)
INSERT OR IGNORE INTO users (user_id, username, password, role, email) 
VALUES (2, 'student1', 'student123', 'Student', 'student1@college.edu');
INSERT OR IGNORE INTO Student (user_id, roll_no, dept_id, full_name) 
VALUES (2, 'CS101', 1, 'Sample Student');

-- Sample Faculty (faculty1 / faculty123)
INSERT OR IGNORE INTO users (user_id, username, password, role, email) 
VALUES (3, 'faculty1', 'faculty123', 'Faculty', 'faculty1@college.edu');
INSERT OR IGNORE INTO Faculty (user_id, dept_id, full_name, designation) 
VALUES (3, 1, 'Prof. Smith', 'Senior Lecturer');
