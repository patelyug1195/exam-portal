package com.exam.system.controller;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.exam.system.dao.MaterialDao;
import com.exam.system.service.impl.MaterialServiceImpl;

@RestController
@RequestMapping("/material")
@CrossOrigin("*")
public class MaterialController {

    @Autowired
    private MaterialServiceImpl materialService;

    @Value("${material.upload.dir:uploads/materials}")
    private String uploadDir;

    // ── Upload (admin) ─────────────────────────────────────────────────────────
    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<String> uploadMaterial(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam(value = "subjectName", required = false, defaultValue = "") String subjectName,
            @RequestParam(value = "uploadedBy", required = false, defaultValue = "") String uploadedBy,
            @RequestParam(value = "file", required = false) MultipartFile file) {

        return materialService.uploadMaterial(title, description, subjectName, uploadedBy, file);
    }

    // ── Update (admin) ─────────────────────────────────────────────────────────
    @PutMapping(value = "/update/{materialId}", consumes = "multipart/form-data")
    public ResponseEntity<String> updateMaterial(
            @PathVariable("materialId") Integer materialId,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam(value = "subjectName", required = false, defaultValue = "") String subjectName,
            @RequestParam(value = "uploadedBy", required = false, defaultValue = "") String uploadedBy,
            @RequestParam(value = "file", required = false) MultipartFile file) throws Exception {

        return materialService.updateMaterial(materialId, title, description, subjectName, uploadedBy, file);
    }

    // ── Get all (admin + student) ──────────────────────────────────────────────
    @GetMapping("/")
    public List<MaterialDao> getAllMaterials() {
        return materialService.getAllMaterials();
    }

    // ── Get by id ──────────────────────────────────────────────────────────────
    @GetMapping("/{materialId}")
    public MaterialDao getMaterialById(@PathVariable("materialId") Integer materialId) throws Exception {
        return materialService.getMaterial(materialId);
    }

    // ── Download file (admin + student) ───────────────────────────────────────
    @GetMapping("/download/{materialId}")
    public ResponseEntity<Resource> downloadMaterial(
            @PathVariable("materialId") Integer materialId) throws Exception {

        MaterialDao materialDao = materialService.getMaterial(materialId);
        String storedFileName = materialDao.getFileName();

        if (storedFileName == null || storedFileName.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Path filePath = Paths.get(uploadDir).toAbsolutePath().normalize().resolve(storedFileName);
        Resource resource;
        try {
            resource = new UrlResource(filePath.toUri());
        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        }

        if (!resource.exists() || !resource.isReadable()) {
            return ResponseEntity.notFound().build();
        }

        String contentType = materialDao.getFileType();
        if (contentType == null || contentType.isEmpty()) {
            try {
                contentType = Files.probeContentType(filePath);
            } catch (IOException ignored) { }
        }
        if (contentType == null) {
            contentType = "application/octet-stream";
        }

        String downloadName = materialDao.getOriginalFileName() != null
                ? materialDao.getOriginalFileName()
                : storedFileName;

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + downloadName + "\"")
                .body(resource);
    }

    // ── Delete (admin) ─────────────────────────────────────────────────────────
    @DeleteMapping("/{materialId}")
    public MaterialDao deleteMaterial(@PathVariable("materialId") Integer materialId) throws Exception {
        return materialService.deleteMaterial(materialId);
    }
}
