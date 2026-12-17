package ru.labs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImportFacade {

    private final ImportService importService;
    private final ImportHistoryService historyService;

    @Autowired
    public ImportFacade(ImportService importService, ImportHistoryService historyService) {
        this.importService = importService;
        this.historyService = historyService;
    }

    public void importMovies(MultipartFile file, String username) {
        try {
            int count = importService.processImport(file);
            historyService.recordHistory(username, "SUCCESS", count);
        } catch (Exception e) {
            historyService.recordHistory(username, "FAILED", 0);
            throw new RuntimeException("Импорт не прошел: " + e.getMessage(), e);
        }
    }
}
