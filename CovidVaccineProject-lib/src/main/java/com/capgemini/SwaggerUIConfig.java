package com.capgemini;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
 
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.AuthorizationScope;
import springfox.documentation.service.BasicAuth;
import springfox.documentation.service.Contact;
import springfox.documentation.service.SecurityReference;
import springfox.documentation.service.SecurityScheme;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
@Configuration
//@EnableSwagger2
@EnableWebMvc
public class SwaggerUIConfig  {
	
	private static final String BASIC_AUTH = "basicAuth";
    private static final String BEARER_AUTH = "Bearer";
 
    @Bean
    public Docket api() {
        return new Docket(DocumentationType.SWAGGER_2).select().
        		apis(RequestHandlerSelectors.basePackage("com.capgemini")).paths(PathSelectors.any()).build().apiInfo(apiInfo())
                .securitySchemes(securitySchemes()).securityContexts(Arrays.asList(securityContext()));
    }
 
    private ApiInfo apiInfo() {
        return new ApiInfo("Product REST API", "Product API to perform CRUD opertations", "1.0", "Terms of service",
                new Contact("Sharmila", "www.capegemini.com", "sharmilatentu007@gmail.com"), "License of API", "API license URL", Collections.emptyList());
    }
 
    private List<SecurityScheme> securitySchemes() {
        return Arrays.asList( new ApiKey(BEARER_AUTH, "Authorization", "header"));
    }
 
    private SecurityContext securityContext() {
        return SecurityContext.builder().securityReferences(Arrays.asList(basicAuthReference(), bearerAuthReference())).forPaths(PathSelectors.ant("/**")).build();
    }
 
    private SecurityReference basicAuthReference() {
        return new SecurityReference(BASIC_AUTH, new AuthorizationScope[0]);
    }
 
    private SecurityReference bearerAuthReference() {
        return new SecurityReference(BEARER_AUTH, new AuthorizationScope[0]);
    }
}
