package bean;
import java.sql.Date;//DBのdateと直接やりとりできる

public class Member {
	//フィールド
	//retireDateがnullなら現役社員
		  private int id;
		  private int employeeId;
		  private String name;
		  private String department;
		  private Date hireDate;
		  private Date retireDate;
		  private String address;
		  private String email;
		  private String phone;

	//コンストラクタ
		  public Member() {}
		  public Member(int id, String name, String department, String address) {
			  this.id = id;
		      this.name = name;
		      this.department = department;
		      this.address = address;
		    }
	//getterメソッド
		  public int getId() { return id; }
		  public int getEmployeeId() { return employeeId; }
		  public String getName() { return name; }
		  public String getDepartment() { return department; }
		  public Date getHireDate() { return hireDate; }
		  public Date getRetireDate() { return retireDate; }
		  public String getAddress() { return address; }
		  public String getEmail() { return email; }
		  public String getPhone() { return phone; }
		  
		  public void setId(int id) { this.id = id; }
		  public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
		  public void setName(String name) { this.name = name; }
		  public void setDepartment(String department) { this.department = department; }
		  public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
		  public void setRetireDate(Date retireDate) { this.retireDate = retireDate; }
		  public void setAddress(String address) { this.address = address; }
		  public void setEmail(String email) { this.email = email; }
		  public void setPhone(String phone) { this.phone = phone; }

}
