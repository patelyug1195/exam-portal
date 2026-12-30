package com.exam.system.entity;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "material")
public class Material {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "material_id")
	private Integer materialId;

	@Column(name = "title")
	private String title;

	@Column(name = "description", columnDefinition = "TEXT")
	private String description;

	// stored filename on disk (used to build download URL)
	@Column(name = "file_name")
	private String fileName;

	// original filename shown to the user
	@Column(name = "original_file_name")
	private String originalFileName;

	// MIME type, e.g. application/pdf
	@Column(name = "file_type")
	private String fileType;

	@Column(name = "subject_name")
	private String subjectName;

	@Column(name = "uploaded_by")
	private String uploadedBy;

	@Column(name = "is_deleted")
	private Boolean isDeleted = false;

	@Column(name = "create_time", columnDefinition = "TIMESTAMP")
	@CreationTimestamp
	private Timestamp createTime;

	@Column(name = "updated_time", columnDefinition = "TIMESTAMP")
	@UpdateTimestamp
	private Timestamp updatedTime;

	public Material() {
		super();
	}

	public Integer getMaterialId() { return materialId; }
	public void setMaterialId(Integer materialId) { this.materialId = materialId; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public String getFileName() { return fileName; }
	public void setFileName(String fileName) { this.fileName = fileName; }

	public String getOriginalFileName() { return originalFileName; }
	public void setOriginalFileName(String originalFileName) { this.originalFileName = originalFileName; }

	public String getFileType() { return fileType; }
	public void setFileType(String fileType) { this.fileType = fileType; }

	public String getSubjectName() { return subjectName; }
	public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

	public String getUploadedBy() { return uploadedBy; }
	public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }

	public Boolean getIsDeleted() { return isDeleted; }
	public void setIsDeleted(Boolean isDeleted) { this.isDeleted = isDeleted; }

	public Timestamp getCreateTime() { return createTime; }
	public void setCreateTime(Timestamp createTime) { this.createTime = createTime; }

	public Timestamp getUpdatedTime() { return updatedTime; }
	public void setUpdatedTime(Timestamp updatedTime) { this.updatedTime = updatedTime; }
}
