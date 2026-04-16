package api.payload;

public class User {
	int id;
	public String username;
	public String FirstName;
	public String lastName;
	public String email;
	public String teleohone_no;
	public String password;
	public String phone;
	public int  userStatus;
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		System.out.println("password is " + password);
		this.password = password;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public int getUserStatus() {
		return userStatus;
	}
	public void setUserStatus(int userStatus) {
		this.userStatus = userStatus;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirstName() {
		return FirstName;
	}
	public void setUserName(String userName) {
		this.username=userName;
	}
	public String getUserName() {
		return username;
	}
	public void setFirstName(String firstName) {
		this.FirstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTeleohone_no() {
		return teleohone_no;
	}
	public void setTeleohone_no(String teleohone_no) {
		this.teleohone_no = teleohone_no;
	}
	

}
