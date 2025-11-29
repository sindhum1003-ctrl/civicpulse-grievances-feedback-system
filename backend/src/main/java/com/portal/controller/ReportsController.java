package com.portal.controller;

import com.portal.model.Complaint;
import com.portal.repo.ComplaintRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.FileWriter;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
public class ReportsController {
    private final ComplaintRepository complaintRepo;
    public ReportsController(ComplaintRepository complaintRepo) { this.complaintRepo = complaintRepo; }

    @GetMapping("/summary")
    public ResponseEntity<?> summary() {
        List<Complaint> all = complaintRepo.findAll();
        var byStatus = all.stream().collect(Collectors.groupingBy(Complaint::getStatus, Collectors.counting()));
        var byCategory = all.stream().collect(Collectors.groupingBy(Complaint::getCategory, Collectors.counting()));
        return ResponseEntity.ok(java.util.Map.of("status", byStatus, "category", byCategory));
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportCsv() throws Exception {
        List<Complaint> all = complaintRepo.findAll();
        String path = "complaints_export.csv";
        try (FileWriter fw = new FileWriter(path)) {
            fw.write("id,title,description,category,priority,status,createdAt,userId\n");
            for (Complaint c : all) {
                fw.write(String.format("%d,%s,%s,%s,%s,%s,%s,%s\n", c.getId(),
                        c.getTitle().replaceAll(","," "), c.getDescription().replaceAll(","," "),
                        c.getCategory(), c.getPriority(), c.getStatus(), c.getCreatedAt(), c.getUser()!=null?c.getUser().getId():"" ));
            }
        }
        byte[] data = java.nio.file.Files.readAllBytes(java.nio.file.Path.of(path));
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=complaints_export.csv").contentType(MediaType.APPLICATION_OCTET_STREAM).body(data);
    }
}
