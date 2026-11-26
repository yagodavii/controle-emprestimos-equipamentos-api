package br.com.emprestimos.equipamentos.service;

import br.com.emprestimos.equipamentos.domain.*;
import br.com.emprestimos.equipamentos.exception.ApiExceptions;
import br.com.emprestimos.equipamentos.repository.UserRepository;
import br.com.emprestimos.equipamentos.web.ApiDtos.UserRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service public class UserService {
    private final UserRepository users; private final PasswordEncoder encoder;
    public UserService(UserRepository users,PasswordEncoder encoder){this.users=users;this.encoder=encoder;}
    public User create(UserRequest r){return createWithRole(r,r.role()==null?Role.EMPLOYEE:r.role());}
    public User createEmployee(UserRequest r){return createWithRole(r,Role.EMPLOYEE);}
    private User createWithRole(UserRequest r,Role role){if(users.existsByEmailIgnoreCase(r.email()))throw new ApiExceptions.Conflict("E-mail já cadastrado");return users.save(new User(r.name(),r.email().toLowerCase(),encoder.encode(r.password()),role));}
    public List<User> findAll(){return users.findAll();}
    public User byEmail(String email){return users.findByEmailIgnoreCase(email).orElseThrow(()->new ApiExceptions.NotFound("Usuário não encontrado"));}
}
