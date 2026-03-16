package com.challenge.car.infrastructure.config;

import com.challenge.car.domain.port.input.SearchUseCase;
import com.challenge.car.domain.port.output.SearchEventPort;
import com.challenge.car.domain.port.output.SearchRepository;
import com.challenge.car.domain.service.SearchService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.FixedLocaleResolver;

import java.util.Locale;

@Configuration
public class BeanConfig {

    @Bean
    public SearchUseCase searchUseCase(SearchEventPort searchEventPort, SearchRepository searchRepository) {
        return new SearchService(searchEventPort, searchRepository);
    }

    @Bean
    public LocaleResolver localeResolver() {
        FixedLocaleResolver localeResolver = new FixedLocaleResolver();
        localeResolver.setDefaultLocale(Locale.ENGLISH);
        return localeResolver;
    }
}