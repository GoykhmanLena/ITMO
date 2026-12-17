package ru.labs.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;
import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;

public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class<?>[] { RootConfig.class, WebSocketConfig.class, SecurityConfig.class };
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[] { WebConfig.class };
    }

    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }

    @Override
        protected void customizeRegistration(ServletRegistration.Dynamic registration) {
            // Параметры:
            // 1. Папка для временных файлов (пустая строка = системная по умолчанию)
            // 2. Максимальный размер одного файла (5 MB = 5 * 1024 * 1024 байт)
            // 3. Максимальный размер всего запроса (20 MB)
            // 4. Порог размера, после которого файл пишется на диск, а не висит в памяти (1 MB)
            MultipartConfigElement multipartConfigElement = new MultipartConfigElement("", 5242880, 20971520, 1048576);
            registration.setMultipartConfig(multipartConfigElement);
        }
}
