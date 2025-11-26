package com.cafe.manager.dto;

public class LoginResponse {

    private Long id;
    private String username;
    private String fullName;
    private String roleName;

    public LoginResponse() {}

    public LoginResponse(Long id, String username, String fullName, String roleName) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.roleName = roleName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
