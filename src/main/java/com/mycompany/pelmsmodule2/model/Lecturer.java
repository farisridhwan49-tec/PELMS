
package com.mycompany.pelmsmodule2.model;

public class Lecturer extends User {

    private String staffId;
    private String department;

    public Lecturer(String name,
                    String email,
                    String password,
                    String phoneNumber,
                    String staffId,
                    String department) {

        super(name,email,password,phoneNumber);

        this.staffId = staffId;
        this.department = department;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getStatus() {
        return "Lecturer";
    }
}
