package ru.hogwarts.school.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.hogwarts.school.model.Student;
import java.util.Collection;
import java.util.List;


public interface StudentRepository extends JpaRepository<Student,Long> {
    Collection<Student> findByAge(int age);

    @Query(value = "SELECT COUNT(*) FROM student",nativeQuery = true)
    int getStudentCount();

    @Query(value = "SELECT AVG(age) FROM student",nativeQuery = true)
    double getAvareAge();

    @Query(value = " SELECT* FROM student ORDER BY id DESC LIMIT 5",nativeQuery = true)
    List<Student> getLastFiveStudents();



}
