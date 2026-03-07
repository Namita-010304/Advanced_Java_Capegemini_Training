package com.cap.Model;

public class User {
    User(){}
    private String name;
    private String email;
    private Long Id;

    public User( Long Id,String name, String email) {
        this.name = name;
        this.email = email;
        this.Id = Id;
    }
    public Long getId() {
        return Id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public void setId(Long id) {
        Id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }
}
