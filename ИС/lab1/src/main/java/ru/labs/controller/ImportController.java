package ru.labs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import ru.labs.service.ImportHistoryService;
import ru.labs.service.ImportService;
import ru.labs.service.ImportFacade;

@Controller
@RequestMapping("/import")
public class ImportController {

    private final ImportHistoryService historyService;
    private final ImportFacade importFacade;

    @Autowired
    public ImportController(ImportFacade importFacade, ImportHistoryService historyService) {
        this.historyService = historyService;
        this.importFacade = importFacade;
    }

    @GetMapping
    public String showImportPage(Model model) {
        model.addAttribute("historyList", historyService.getHistoryForCurrentUser());
        return "import/index";
    }

    @PostMapping
    public String handleFileUpload(@RequestParam("file") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Файл не выбран!");
            model.addAttribute("historyList", historyService.getHistoryForCurrentUser());
            return "import/index";
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        try {
            importFacade.importMovies(file, username);
            model.addAttribute("success", "Импорт успешно завершен!");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        model.addAttribute("historyList", historyService.getHistoryForCurrentUser());
        return "import/index";
    }

}
