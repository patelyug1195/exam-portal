package com.exam.system.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.exam.system.dao.MaterialDao;
import com.exam.system.entity.Material;
import com.exam.system.repository.MaterialRepository;
import com.exam.system.service.MaterialService;

@Service
public class MaterialServiceImpl implements MaterialService {

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Value("${material.upload.dir:uploads/materials}")
    private String uploadDir;

    // ── Upload material ────────────────────────────────────────────────────────
    @Override
    public ResponseEntity<String> uploadMaterial(
            String title, String description,
            String subjectName, String uploadedBy,
            MultipartFile file) {

        String storedFileName = null;
        String originalFileName = null;
        String fileType = null;

        if (file != null && !file.isEmpty()) {
            try {
                storedFileName = saveFile(file);
                originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
                fileType = file.getContentType();
            } catch (IOException e) {
                return ResponseEntity.internalServerError()
                        .body("{\"message\":\"File upload failed: " + e.getMessage() + "\"}");
            }
        }

        Material material = new Material();
        material.setTitle(title);
        material.setDescription(description);
        material.setSubjectName(subjectName);
        material.setUploadedBy(uploadedBy);
        material.setFileName(storedFileName);
        material.setOriginalFileName(originalFileName);
        material.setFileType(fileType);

        materialRepository.save(material);

        JSONObject json = new JSONObject();
        json.put("message", "Material uploaded successfully..!!");
        return ResponseEntity.ok(json.toString());
    }

    // ── Update material ────────────────────────────────────────────────────────
    @Override
    public ResponseEntity<String> updateMaterial(
            Integer materialId,
            String title, String description,
            String subjectName, String uploadedBy,
            MultipartFile file) {

        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new RuntimeException("Material not found: " + materialId));

        material.setTitle(title);
        material.setDescription(description);
        material.setSubjectName(subjectName);
        material.setUploadedBy(uploadedBy);

        // Replace file only if a new one was provided
        if (file != null && !file.isEmpty()) {
            // delete old file if it exists
            deleteStoredFile(material.getFileName());
            try {
                String storedFileName = saveFile(file);
                material.setFileName(storedFileName);
                material.setOriginalFileName(StringUtils.cleanPath(file.getOriginalFilename()));
                material.setFileType(file.getContentType());
            } catch (IOException e) {
                return ResponseEntity.internalServerError()
                        .body("{\"message\":\"File upload failed: " + e.getMessage() + "\"}");
            }
        }

        materialRepository.save(material);

        JSONObject json = new JSONObject();
        json.put("message", "Material updated successfully..!!");
        return ResponseEntity.ok(json.toString());
    }

    // ── Get all ────────────────────────────────────────────────────────────────
    @Override
    public List<MaterialDao> getAllMaterials() {
        return materialRepository.findByIsDeletedIsFalse()
                .stream()
                .map(this::materialToDao)
                .collect(Collectors.toList());
    }

    // ── Get by id ──────────────────────────────────────────────────────────────
    @Override
    public MaterialDao getMaterial(Integer materialId) throws Exception {
        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new Exception("Material not found: " + materialId));
        if (Boolean.TRUE.equals(material.getIsDeleted())) {
            throw new Exception("Material has been deleted");
        }
        return materialToDao(material);
    }

    // ── Soft delete ────────────────────────────────────────────────────────────
    @Override
    public MaterialDao deleteMaterial(Integer materialId) throws Exception {
        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new Exception("Material not found: " + materialId));
        material.setIsDeleted(true);
        materialRepository.save(material);
        return materialToDao(material);
    }

    // ── Helpers ────────────────────────────────────────────────────────────────

    /** Save file to disk and return the generated unique filename. */
    private String saveFile(MultipartFile file) throws IOException {
        Path dir = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(dir);

        String ext = "";
        String original = file.getOriginalFilename();
        if (original != null && original.contains(".")) {
            ext = original.substring(original.lastIndexOf("."));
        }
        String uniqueName = UUID.randomUUID().toString() + ext;
        Path target = dir.resolve(uniqueName);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        return uniqueName;
    }

    /** Delete a previously stored file from disk (best-effort). */
    private void deleteStoredFile(String fileName) {
        if (fileName == null || fileName.isEmpty()) return;
        try {
            Path filePath = Paths.get(uploadDir).toAbsolutePath().normalize().resolve(fileName);
            Files.deleteIfExists(filePath);
        } catch (IOException ignored) { }
    }

    public Material daoToMaterial(MaterialDao dao) {
        return modelMapper.map(dao, Material.class);
    }

    public MaterialDao materialToDao(Material material) {
        return modelMapper.map(material, MaterialDao.class);
    }
}
