package com.exam.system.entity;

import java.sql.Timestamp;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "year")
public class Year {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "year_id")
	private Integer yearId;

	@Column(name = "year")
	private String year; // string

	// fk
	// department_id
	@ManyToOne
	private Department department;

	@Column(name = "is_deleted")
	private Boolean isDeleted = false;

	@Column(name = "create_time", columnDefinition = "TIMESTAMP")
	@CreationTimestamp
	private Timestamp createTime;

	@Column(name = "updated_time", columnDefinition = "TIMESTAMP")
	@UpdateTimestamp
	private Timestamp updatedTime;

	public Year() {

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

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Timestamp getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Timestamp createTime) {
		this.createTime = createTime;
	}

	public Timestamp getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(Timestamp updatedTime) {
		this.updatedTime = updatedTime;
	}

}
