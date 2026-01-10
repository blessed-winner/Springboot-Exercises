package com.xenon.user_registration;

public class User {
    private long id;
    private String email;
    private String password;
    private String name;

     @Override
    public String toString() {
        return "User{name='" + name + "', email='" + email + "'}";
    }

    public User(long id, String email, String password, String name){
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
    }
  

    public void setId(long id){this.id = id;}
    public long getId(){ return id; }

    public void setEmail(String email){this.email = email;}
    public String getEmail(){ return email; }

    public void setPassword(String password){this.password = password;}
    public String getPassword(){ return password; }

    public void setName(String name){this.name = name;}
    public String getName(){ return name; }
}
