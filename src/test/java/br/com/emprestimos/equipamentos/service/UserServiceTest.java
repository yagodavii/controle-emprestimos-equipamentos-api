package br.com.emprestimos.equipamentos.service;

import br.com.emprestimos.equipamentos.domain.*;
import br.com.emprestimos.equipamentos.repository.UserRepository;
import br.com.emprestimos.equipamentos.web.ApiDtos.UserRequest;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {
    @Mock UserRepository repository; @Mock PasswordEncoder encoder; UserService service;
    @BeforeEach void setup(){MockitoAnnotations.openMocks(this);service=new UserService(repository,encoder);}
    @Test void criaUsuarioComRolePadrao(){when(repository.existsByEmailIgnoreCase(anyString())).thenReturn(false);when(encoder.encode("secret1")).thenReturn("hash");when(repository.save(any())).thenAnswer(i->i.getArgument(0));User u=service.create(new UserRequest("Ana","ana@empresa.com","secret1",null));assertEquals(Role.EMPLOYEE,u.getRole());assertEquals("hash",u.getPassword());}
    @Test void criaUsuarioAdmin(){when(repository.existsByEmailIgnoreCase(anyString())).thenReturn(false);when(repository.save(any())).thenAnswer(i->i.getArgument(0));User u=service.create(new UserRequest("A","a@e.com","123456",Role.ADMIN));assertEquals(Role.ADMIN,u.getRole());}
    @Test void rejeitaEmailDuplicado(){when(repository.existsByEmailIgnoreCase("a@e.com")).thenReturn(true);assertThrows(RuntimeException.class,()->service.create(new UserRequest("A","a@e.com","123456",null)));verify(repository,never()).save(any());}
    @Test void buscaPorEmail(){User u=new User("A","a@e.com","x",Role.EMPLOYEE);when(repository.findByEmailIgnoreCase("a@e.com")).thenReturn(Optional.of(u));assertSame(u,service.byEmail("a@e.com"));}
    @Test void erroAoBuscarEmailAusente(){when(repository.findByEmailIgnoreCase(anyString())).thenReturn(Optional.empty());assertThrows(RuntimeException.class,()->service.byEmail("none@e.com"));}
    @Test void listaUsuarios(){when(repository.findAll()).thenReturn(List.of(new User("A","a@e.com","x",Role.EMPLOYEE)));assertEquals(1,service.findAll().size());}
}
