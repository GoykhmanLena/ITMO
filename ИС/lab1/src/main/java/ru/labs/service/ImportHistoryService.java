package ru.labs.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import ru.labs.dao.ImportHistoryDao;
import ru.labs.dao.UserDao;
import ru.labs.dto.ImportHistoryDto;
import ru.labs.model.AppUser;
import ru.labs.model.ImportHistory;

@Service
@Transactional
public class ImportHistoryService {

    private final ImportHistoryDao historyDao;
    private final UserDao userDao;

    @Autowired
    public ImportHistoryService(ImportHistoryDao historyDao, UserDao userDao) {
        this.historyDao = historyDao;
        this.userDao = userDao;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void recordHistory(String username, String status, Integer addedCount) {
        AppUser user = userDao.findByUsername(username);
        ImportHistory history = new ImportHistory();
        history.setUser(user);
        history.setStatus(status);
        history.setAddedCount(addedCount);
        historyDao.save(history);
    }

    @Transactional(readOnly = true)
    public List<ImportHistoryDto> getHistoryForCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = auth.getName();

        AppUser currentUser = userDao.findByUsername(currentUsername);

        List<ImportHistory> entities;

        if ("ADMIN".equals(currentUser.getRole())) {
            entities = historyDao.findAll();
        } else {
            entities = historyDao.findByUserId(currentUser.getId());
        }
        return entities.stream().map(this::convertToDto).collect(Collectors.toList());
    }


    private ImportHistoryDto convertToDto(ImportHistory history) {
        ImportHistoryDto dto = new ImportHistoryDto();
        dto.setId(history.getId());
        dto.setStatus(history.getStatus());
        dto.setAddedCount(history.getAddedCount());
        dto.setCreatedAt(history.getCreatedAt());
        dto.setUsername(history.getUser().getUsername());
        return dto;
    }
}
