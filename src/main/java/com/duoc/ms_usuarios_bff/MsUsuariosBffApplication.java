package com.duoc.ms_usuarios_bff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsUsuariosBffApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsUsuariosBffApplication.class, args);
	}

}
