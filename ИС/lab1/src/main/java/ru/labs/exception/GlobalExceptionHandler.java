package ru.labs.exception;

import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.transaction.TransactionSystemException;

import ru.labs.exception.DuplicateEntityException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({ConcurrencyFailureException.class, TransactionSystemException.class})
        @ResponseStatus(HttpStatus.CONFLICT) // 409
        public String handleConcurrencyFailure(Exception ex, Model model) {
            model.addAttribute("error", "Действие отменено: объект был изменен или удален другим пользователем в то же самое время (конфликт транзакций). Пожалуйста, обновите страницу и попробуйте снова.");
            return "error/409";
        }

    @ExceptionHandler(DuplicateEntityException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleDuplicateEntity(DuplicateEntityException ex, Model model) {
        model.addAttribute("error", ex.getMessage());
        return "error/409";
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleDataIntegrityViolation(DataIntegrityViolationException ex, Model model) {
        model.addAttribute("error", "База данных отклонила запрос: нарушение уникальности данных или ссылочной целостности.");
        return "error/409";
    }
}
