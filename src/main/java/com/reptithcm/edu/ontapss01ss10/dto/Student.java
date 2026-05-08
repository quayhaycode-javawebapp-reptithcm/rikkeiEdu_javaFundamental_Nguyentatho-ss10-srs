package com.reptithcm.edu.ontapss01ss10.dto;


import com.reptithcm.edu.ontapss01ss10.validation.ValidId;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Student {
    @NotBlank(message = "id is required")
    @ValidId
    private String id;

    @NotBlank(message = "name is required")
    private String name;

    @Max(value = 100, message = "max age is 100")
    @Min(value = 0, message = "min age is 0")
    private int age;

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Student() {
    }

    public Student(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}
