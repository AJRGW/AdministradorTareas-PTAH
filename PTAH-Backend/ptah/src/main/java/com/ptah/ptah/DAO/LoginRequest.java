package com.ptah.ptah.DAO;

public class LoginRequest {
	private String nickname;
	private String password;
	
    // Constructores
    public LoginRequest() {}

    public LoginRequest(String nickname, String password) {
        this.nickname = nickname;
        this.password = password;
    }

    // Getters y setters
    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
