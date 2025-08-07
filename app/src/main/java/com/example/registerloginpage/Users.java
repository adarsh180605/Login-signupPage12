package com.example.registerloginpage;

public class Users {
    String name ,age,phoneNo,email,username;

    public Users() {
    }

    public Users(String name, String age, String phoneNo, String email, String username) {
        this.name = name;
        this.age = age;
        this.phoneNo = phoneNo;
        this.email = email;
        this.username = username;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
