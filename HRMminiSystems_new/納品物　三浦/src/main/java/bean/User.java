package bean;

public class User {
	  private int id;
	  private String username;
	  private String password;
	  private String role;
	  private int employeeId;
	
public User() {}
public User(int id,String username,String password,String role,int employeeId) {
	this.id=id;
	this.username=username;
	this.password=password;
	this.role=role;
	this.employeeId=employeeId;
}
public int getId() {
	return id;
}
public String getUsername() {
	return username;
}
public String getPassword() {
	return password;
}
public String getRole() {
	return role;
}
public int getEmployeeId() {
	return employeeId;
}

public void setId(int id) {
	this.id = id;
}
public void setUsername(String username) {
	this.username=username;
}
public void setPassword(String password) {
	this.password=password;
}
public void setRole(String role) {
	this.role=role;
}
public void setEmployeeId(int employeeId) {
	this.employeeId=employeeId;
}
}

