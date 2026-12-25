package com.example.demo.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginInput {

    @NotBlank(message = "ユーザー名またはメールアドレスを入力してください")
    @Size(min = 1)
    private String username;

    @NotBlank(message = "パスワードを入力してください")
    @Size(min = 1, max = 20)
    private String password;

    public LoginInput() {
    }

    public LoginInput(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
