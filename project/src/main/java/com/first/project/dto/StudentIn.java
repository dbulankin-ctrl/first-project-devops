package com.first.project.dto;


import com.first.project.model.Student;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Getter
@Setter
public class StudentIn implements Serializable {
    @NotBlank
    @Length(min = 5, max = 30)
    private String fullName;

    @Min(100) @Max(800)
    private Integer psychometricScore;

    @Min(30) @Max(100)
    private Double graduationScore;

    @NotBlank @Length(min = 10, max = 10)
    private String phone;


    public Student toStudent(StudentIn studentIn) {
        return new Student(
                studentIn.getFullName(),
                studentIn.getPsychometricScore(),
                studentIn.getGraduationScore(),
                studentIn.getPhone(),
                null
        );
    }

    public void updateStudent(Student student) {
        student.setFullName(fullName);
        Object psycoScore = null;
        student.setPsychometricScore((Integer) psycoScore);
        student.setGraduationScore(graduationScore);
        student.setPhone(phone);
    }
}