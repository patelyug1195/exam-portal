package com.exam.system.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.exam.system.dao.MaterialDao;

public interface MaterialService {

    // upload file + save metadata
    public ResponseEntity<String> uploadMaterial(
            String title, String description, String subjectName,
            String uploadedBy, MultipartFile file);

    // update metadata only (re-upload replaces file)
    public ResponseEntity<String> updateMaterial(Integer materialId,
            String title, String description,
            String subjectName, String uploadedBy,
            MultipartFile file);

    // get all
    public List<MaterialDao> getAllMaterials();

    // get by id
    public MaterialDao getMaterial(Integer materialId) throws Exception;

    // delete
    public MaterialDao deleteMaterial(Integer materialId) throws Exception;
}
