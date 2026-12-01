package com.inspirecamp7.myspringbootproject4;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

//@Configuration + @ComponentScan + @EnableAutoConfiguration
SpringBoot4 project first commit)
@SpringBootApplication
public class MySpringBootProject4Application {

	public static void main(String[] args) {

		SpringApplication.run(MySpringBootProject4Application.class, args);
	}

		//SpringApplication.run(MySpringBootProject4Application.class, args);
        SpringApplication application = new SpringApplication(MySpringBootProject4Application.class);

        application.run(args);
    }
(SpringApplication update)

    @Bean
    public String helloBean() {
        return new String("Hello 스프링부트");
    }
    (SpringBoot4 project first commit)
}
