package com.REST.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // automatically generates boilerplate code for getters, setters,hashcode,toString etc.
@AllArgsConstructor
@NoArgsConstructor
public class Studentdto {

    private long id;
    private String name;
    private String email;
    private int age;
    private String education;
}
