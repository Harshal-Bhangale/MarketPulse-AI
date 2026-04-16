package com.marketpulse.auth_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "auth_users")
public class UserAuth {

    @Id
    @Column(nullable = false, unique = true, updatable = false)
    @NotBlank(message = "Username required")
    private String username;

    @Column(nullable = false)
    @NotBlank(message = "Password required")
    private String password;

    @Column(nullable = false)
    @NotBlank(message = "Role required")
    private String role;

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
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}

}
