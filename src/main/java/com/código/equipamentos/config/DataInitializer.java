package br.com.emprestimos.equipamentos.config;

import br.com.emprestimos.equipamentos.domain.*;
import br.com.emprestimos.equipamentos.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration public class DataInitializer {
    @Bean CommandLineRunner seed(UserRepository users,PasswordEncoder encoder){return args->{if(!users.existsByEmailIgnoreCase("admin@empresa.com"))users.save(new User("Administrador","admin@empresa.com",encoder.encode("admin123"),Role.ADMIN));};}
}
