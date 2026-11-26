package br.com.emprestimos.equipamentos.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="users", uniqueConstraints=@UniqueConstraint(name="uk_user_email", columnNames="email"))
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(nullable=false) private String email;
    @Column(nullable=false) private String password;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role = Role.EMPLOYEE;
    @Column(nullable=false) private Instant createdAt = Instant.now();
    protected User() {}
    public User(String name,String email,String password,Role role){this.name=name;this.email=email;this.password=password;this.role=role;}
    public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public String getPassword(){return password;}
    public Role getRole(){return role;} public void setPassword(String password){this.password=password;}
}
