package com.exam.system.dao;


public class SubjectDao {

    private Integer subjectId;
	private String subjectName;
	private String subjectDesc;
	private Integer yearId;
	private DepartmentDao department;
	private String year;
	private Boolean isDeleted = false;
	
	
	public SubjectDao() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Integer getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(Integer subjectId) {
		this.subjectId = subjectId;
	}
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}
	public String getSubjectDesc() {
		return subjectDesc;
	}
	public void setSubjectDesc(String subjectDesc) {
		this.subjectDesc = subjectDesc;
	}
	public Integer getYearId() {
		return yearId;
	}
	public void setYearId(Integer yearId) {
		this.yearId = yearId;
	}
	public DepartmentDao getDepartment() {
		return department;
	}
	public void setDepartment(DepartmentDao department) {
		this.department = department;
	}

	
	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	
	
}
