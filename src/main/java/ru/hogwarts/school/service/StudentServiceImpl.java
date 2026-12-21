package ru.hogwarts.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;


import java.util.Collection;
import java.util.HashMap;
import java.util.List;


@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student findStudent(long id) {
        return studentRepository.findById(id).orElse(null);

    }

    @Override
    public Student editStudent(long id, Student student) {
        if (!studentRepository.existsById(student.getId())) {
            return null;
        }

        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(long id) {
        studentRepository.deleteById(id);
    }


    @Override
    public Collection<Student> findByAge(int age) {
        return studentRepository.findByAge(age);
    }

        @Override
        public int getStudentsCount() {
            return studentRepository.getStudentCount();
        }

        @Override
        public double getAvareAge() {
            Double avareAge = studentRepository.getAvareAge();
            return avareAge != null ? avareAge : 0.0;
        }

        @Override
        public List<Student> getLastFiveStudents() {
            return studentRepository.getLastFiveStudents();
        }
    }
