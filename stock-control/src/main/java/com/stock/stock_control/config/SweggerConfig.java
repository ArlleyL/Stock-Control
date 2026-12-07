package com.stock.stock_control.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SweggerConfig {

	@Bean
	public OpenAPI customOpenApi() {
		return new OpenAPI().info(new Info()
				.title("Stock Control")
				.version("1.0.0")
				.description("Sistema de controle e gerenciamento de estoque de produtos de mercado")
				.license(new License()
						.name("MIT")
						)
			);
	}
}
