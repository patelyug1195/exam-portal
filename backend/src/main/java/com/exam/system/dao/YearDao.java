package com.exam.system.dao;

import com.exam.system.entity.Department;

public class YearDao {

    private Integer yearId;
	private String year;
	private DepartmentDao department;
	private Boolean isDeleted = false;
	
	public YearDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Integer getYearId() {
		return yearId;
	}
	public void setYearId(Integer yearId) {
		this.yearId = yearId;
	}
	
	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public DepartmentDao getDepartment() {
		return department;
	}
	public void setDepartment(DepartmentDao department) {
		this.department = department;
	}
	
	public Department getDeprtmentById(Integer departmentId) {
		
		
		return null;
		
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	
}
