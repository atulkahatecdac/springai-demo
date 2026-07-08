package com.example.springai_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

@SpringBootApplication
public class SpringaiDemoApplication {

	public static void main(String[] args) {
		loadDotEnv();
		SpringApplication.run(SpringaiDemoApplication.class, args);
	}

	private static void loadDotEnv() {
		try (InputStream in = SpringaiDemoApplication.class.getResourceAsStream("/.env")) {
			if (in == null) {
				return;
			}
			Properties props = new Properties();
			props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
			props.forEach((key, value) -> {
				String name = key.toString();
				if (System.getProperty(name) == null && System.getenv(name) == null) {
					System.setProperty(name, value.toString());
				}
			});
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

}
