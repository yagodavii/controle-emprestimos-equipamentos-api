package br.com.emprestimos.equipamentos;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc class ApiIntegrationTest {
    @Autowired MockMvc mvc;
    @Test void swaggerPublico() throws Exception {mvc.perform(get("/v3/api-docs")).andExpect(status().isOk());}
    @Test void rotaProtegidaSemTokenRetorna401() throws Exception {mvc.perform(get("/api/equipments")).andExpect(status().isUnauthorized());}
    @Test void cadastroValidoRetorna201Ou200() throws Exception {mvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Teste\",\"email\":\"teste.integration@empresa.com\",\"password\":\"123456\"}")).andExpect(status().is2xxSuccessful());}
    @Test void loginDoAdminRetornaToken() throws Exception {mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content("{\"email\":\"admin@empresa.com\",\"password\":\"admin123\"}")).andExpect(status().isOk()).andExpect(jsonPath("$.token").isString());}
}
