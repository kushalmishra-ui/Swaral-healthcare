package com.Swarall_Managemant_1.Swaral.Healthcare.Filestorage;


import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Path;

public interface FileStorageService {
    String storeFile(MultipartFile file) throws Exception;
    Path loadFileAsPath(String fileName);
}

