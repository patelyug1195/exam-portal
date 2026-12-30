


package com.exam.system.dao;

public class StudentDao  {

    private Integer studentId;
	private String firstName;
	private String lastName;
	private String username;
	private String email;
	private String phone;
	private String password;
	private Boolean enable = true;
	private DepartmentDao department;
	private RoleDao role;
	private YearDao year;
	private Boolean isDeleted = false;
	
//	private Set<Authority>authorities ;
//	private Boolean isUserPresent = false;
	
	
	public StudentDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public StudentDao(Integer studentId, String firstName, String lastName, String username, String email, String phone,
		String password, Boolean enable, DepartmentDao department, RoleDao role, YearDao year, Boolean isDeleted) {
	super();
	this.studentId = studentId;
	this.firstName = firstName;
	this.lastName = lastName;
	this.username = username;
	this.email = email;
	this.phone = phone;
	this.password = password;
	this.enable = enable;
	this.department = department;
	this.role = role;
	this.year = year;
	this.isDeleted = isDeleted;
}


	public Integer getStudentId() {
		return studentId;
	}
	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Boolean getEnable() {
		return enable;
	}
	public void setEnable(Boolean enable) {
		this.enable = enable;
	}
	public DepartmentDao getDepartment() {
		return department;
	}
	public void setDepartment(DepartmentDao department) {
		this.department = department;
	}
	public RoleDao getRole() {
		return role;
	}
	public void setRole(RoleDao role) {
		this.role = role;
	}
	public YearDao getYear() {
		return year;
	}
	public void setYear(YearDao year) {
		this.year = year;
	}
	public Boolean getIsDeleted() {
		return isDeleted;
	}
	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	
	
	
}
