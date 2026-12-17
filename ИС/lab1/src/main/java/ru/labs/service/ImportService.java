package ru.labs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import ru.labs.dto.MovieDto;
import ru.labs.dto.MoviesImportRequest;

@Service
public class ImportService {

    private final MovieService movieService;

    @Autowired
    public ImportService(MovieService movieService) {
        this.movieService = movieService;
    }

    @Transactional(rollbackFor = Exception.class, isolation = Isolation.SERIALIZABLE)
    public int processImport(MultipartFile file) {
        int count = 0;

        MoviesImportRequest request;
        try {
            XmlMapper xmlMapper = new XmlMapper();
            xmlMapper.registerModule(new JavaTimeModule());
            xmlMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            request = xmlMapper.readValue(file.getInputStream(), MoviesImportRequest.class);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка чтения XML: " + e.getMessage(), e);
        }

        if (request.getMovies() == null || request.getMovies().isEmpty()) {
            throw new IllegalArgumentException("Файл пуст или имеет неверный формат");
        }

        for (MovieDto dto : request.getMovies()) {
            try {
                movieService.create(dto);
                count++;
            } catch (Exception e) {
                System.out.println("Ошибка при создании фильма: " + e.getMessage());
            }
        }

        return count;
    }
}
