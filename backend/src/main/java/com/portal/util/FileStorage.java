package com.portal.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

@Component
public class FileStorage {
    @Value("${app.uploadDir}")
    private String uploadDir;

    public List<String> saveFiles(MultipartFile[] files) throws Exception {
        List<String> paths = new ArrayList<>();
        if (files == null) return paths;
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();
        for (MultipartFile f : files) {
            String filename = System.currentTimeMillis()+"-"+f.getOriginalFilename().replaceAll("\\s+","_");
            Path p = Path.of(uploadDir, filename);
            Files.copy(f.getInputStream(), p, StandardCopyOption.REPLACE_EXISTING);
            paths.add("/"+uploadDir+"/"+filename);
        }
        return paths;
    }
}
