package be.kdg.programming5.movieinfoproject;


import be.kdg.programming5.movieinfoproject.controllers.converter.StringtoGenreConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MyWebConfiguration implements WebMvcConfigurer {

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new StringtoGenreConverter());
    }
}
