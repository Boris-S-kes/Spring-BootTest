package ru.hogwarts.school.service;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
   private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(Student student) {
        logger.info("Was invoked method for create student");
        return studentRepository.save(student);
    }

    @Override
    public Student findStudent(long id) {
        logger.info("Was invoked method for find student id");
        logger.debug("Searching for student witch id{}",id);
        return studentRepository.findById(id).orElseGet(() -> {
            logger.warn("Student witch id = {} was not foun", id);
            return null;
        });

    }

    @Override
    public Student editStudent(long id, Student student) {
        logger.info("Was invoked method for edit student");

        if (!studentRepository.existsById(student.getId())) {
            logger.error("There is no student with id = {}",id);
            return null;
        }
       logger.debug("Updating student witch id = {};{}",id,student);
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(long id) {
        logger.info("Was invoked method for delete student");
        studentRepository.deleteById(id);
    }


    @Override
    public Collection<Student> findByAge(int age) {
        logger.info("Was invoked method for find students by age");
        return studentRepository.findByAge(age);
    }

        @Override
        public int getStudentsCount() {
        logger.info("Was invoked method for get students count");
            return studentRepository.getStudentCount();
        }

        @Override
        public double getAvareAge() {
        logger.info("Was invoked method for get average ege students");
            Double avareAge = studentRepository.getAvareAge();
            return avareAge != null ? avareAge : 0.0;
        }

        @Override
        public List<Student> getLastFiveStudents() {
        logger.info("Was invoked get last five students");
            return studentRepository.getLastFiveStudents();
        }
    }
