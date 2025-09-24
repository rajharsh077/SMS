USE ums;

INSERT INTO admins (username, password) VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE password=VALUES(password);

INSERT INTO students (id, name, course, grade, password) VALUES
  (101, 'Harsh Raj', 'CSE', 0.0, '1234'),
  (102, 'Priya', 'ECE', 0.0, 'abcd')
ON DUPLICATE KEY UPDATE name=VALUES(name), course=VALUES(course), grade=VALUES(grade), password=VALUES(password);

INSERT INTO teachers (id, name, subject, salary, password) VALUES
  (201, 'Dr. Kumar', 'Maths', 70000, 't123'),
  (202, 'Ms. Sharma', 'Physics', 68000, 'p456')
ON DUPLICATE KEY UPDATE name=VALUES(name), subject=VALUES(subject), salary=VALUES(salary), password=VALUES(password);
