
package com.mycompany.pelmsmodule2.model;

    public class Admin extends User {

    private String adminId;

    public Admin(String name,
                 String email,
                 String password,
                 String phoneNumber,
                 String adminId) {

        super(name,email,password,phoneNumber);

        this.adminId = adminId;
    }

    public String getAdminId() {
        return adminId;
    }

    @Override
    public String getStatus() {
        return "Admin";
    }

    public void approveUser(User user) {

        System.out.println(
                user.getName() +
                " approved");
    }

    public void rejectUser(User user) {

        System.out.println(
                user.getName() +
                " rejected");
    }
}
