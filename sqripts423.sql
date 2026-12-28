SELECT s.name AS student_name,
s.age,
f.name AS faculty_name,
FROM student s
LEFT JOIN faculty f ON s.faculty_id = f.id;

SELECT s.name AS student.name,
s.age,
FROM student.s
LEFT JOIN avatar a ON s.id = a.student.id;

