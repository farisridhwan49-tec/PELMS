
package com.mycompany.pelmsmodule2.model;

public class Student extends User {
    private String matricNumber;
    private String programme;

    public Student(String name,
                   String email,
                   String password,
                   String phoneNumber,
                   String matricNumber,
                   String programme) {

        super(name,email,password,phoneNumber);

        this.matricNumber = matricNumber;
        this.programme = programme;
    }

    public String getMatricNumber() {
        return matricNumber;
    }

    public String getProgramme() {
        return programme;
    }

    @Override
    public String getStatus() {
        return "Student";
    }
}
