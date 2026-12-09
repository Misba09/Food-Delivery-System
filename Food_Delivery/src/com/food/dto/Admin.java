
package com.food.dto;

public class Admin {

    private int admin_id;
    private String admin_name;
    private String username;
    private String password;

    // Default Constructor
    public Admin() {

    }

    // Parameterized Constructor
    public Admin(int adminId, String adminName,
                 String username, String password) {
        this.admin_id = adminId;
        this.admin_name = adminName;
        this.username = username;
        this.password = password;
    }

    public int getAdminId() {
        return admin_id;
    }

    public void setAdminId(int adminId) {
        this.admin_id = adminId;
    }

    public String getAdminName() {
        return admin_name;
    }

    public void setAdminName(String adminName) {
        this.admin_name = adminName;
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

	@Override
	public String toString() {
		return "Admin [adminId=" + admin_id + ", adminName=" + admin_name + ", username=" + username + "]";
	}
    
    
}
