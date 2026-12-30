package com.exam.system.dao;


public class DepartmentDao {

    private Integer departmentId;
	private String departmentName;
	private String departmentDesc;
	private Boolean isDeleted = false;
	
	public DepartmentDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	public DepartmentDao(Integer departmentId, String departmentName, String departmentDesc) {
		this.departmentId = departmentId;
		this.departmentName = departmentName;
		this.departmentDesc = departmentDesc;
	}



	public Integer getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDepartmentDesc() {
		return departmentDesc;
	}

	public void setDepartmentDesc(String departmentDesc) {
		this.departmentDesc = departmentDesc;
	}



	public Boolean getIsDeleted() {
		return isDeleted;
	}



	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}



	
	
}
