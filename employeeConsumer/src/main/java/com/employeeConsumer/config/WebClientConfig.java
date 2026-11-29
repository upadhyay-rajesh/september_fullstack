package com.employeeConsumer.config;



import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.netty.http.client.HttpClient;

import io.netty.channel.ChannelOption;

@Configuration
public class WebClientConfig {
/*
    @Value("${employee.service.base-url}")
    private String baseUrl;

    @Value("${employee.service.connection-timeout}")
    private int connectionTimeout;

    @Value("${employee.service.response-timeout}")
    private Duration responseTimeout;

    @Bean
    public WebClient employeeWebClient(
            WebClient.Builder builder) {

        HttpClient httpClient = HttpClient.create()
            .option(
                ChannelOption.CONNECT_TIMEOUT_MILLIS,
                connectionTimeout
            )
            .responseTimeout(responseTimeout);

        return builder
            .baseUrl(baseUrl)
            .clientConnector(
                new ReactorClientHttpConnector(httpClient)
            )
            .defaultHeader(
                HttpHeaders.CONTENT_TYPE,
                MediaType.APPLICATION_JSON_VALUE
            )
            .defaultHeader(
                HttpHeaders.ACCEPT,
                MediaType.APPLICATION_JSON_VALUE
            )
            .build();
    }*/
}
