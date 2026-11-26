package br.com.emprestimos.equipamentos.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="loans")
public class Loan {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private User employee;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private Equipment equipment;
    @Column(nullable=false) private Instant loanedAt;
    @Column(nullable=false) private Instant dueAt;
    private Instant returnedAt;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private LoanStatus status=LoanStatus.ACTIVE;
    protected Loan() {}
    public Loan(User employee,Equipment equipment,Instant loanedAt,Instant dueAt){this.employee=employee;this.equipment=equipment;this.loanedAt=loanedAt;this.dueAt=dueAt;}
    public Long getId(){return id;} public User getEmployee(){return employee;} public Equipment getEquipment(){return equipment;} public Instant getLoanedAt(){return loanedAt;} public Instant getDueAt(){return dueAt;} public Instant getReturnedAt(){return returnedAt;} public LoanStatus getStatus(){return status;}
    public void returnLoan(Instant returnedAt){this.returnedAt=returnedAt;this.status=LoanStatus.RETURNED;}
    public boolean isOverdue(Instant now){return status==LoanStatus.ACTIVE && dueAt.isBefore(now);}
}
