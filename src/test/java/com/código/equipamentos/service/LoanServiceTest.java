package br.com.emprestimos.equipamentos.service;

import br.com.emprestimos.equipamentos.domain.*; import br.com.emprestimos.equipamentos.repository.*;
import org.junit.jupiter.api.*; import org.mockito.*; import java.util.*;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;

class LoanServiceTest {
    @Mock LoanRepository loans; @Mock UserRepository users; @Mock EquipmentRepository equipments; LoanService service;
    @BeforeEach void setup(){MockitoAnnotations.openMocks(this);service=new LoanService(loans,users,equipments);}
    @Test void criaEmprestimoComPrazoDe14Dias(){User u=new User("A","a@e.com","x",Role.EMPLOYEE);Equipment e=mock(Equipment.class);when(users.findByEmailIgnoreCase("a@e.com")).thenReturn(Optional.of(u));when(loans.hasOverdueLoan(eq("a@e.com"),any())).thenReturn(false);when(equipments.findById(1L)).thenReturn(Optional.of(e));when(e.getStatus()).thenReturn(EquipmentStatus.AVAILABLE);when(loans.save(any())).thenAnswer(i->i.getArgument(0));Loan loan=service.create(1L,"a@e.com");assertEquals(14,java.time.Duration.between(loan.getLoanedAt(),loan.getDueAt()).toDays());verify(e).loan();}
    @Test void bloqueiaColaboradorEmAtraso(){User u=new User("A","a@e.com","x",Role.EMPLOYEE);when(users.findByEmailIgnoreCase(anyString())).thenReturn(Optional.of(u));when(loans.hasOverdueLoan(anyString(),any())).thenReturn(true);assertThrows(RuntimeException.class,()->service.create(1L,"a@e.com"));verifyNoInteractions(equipments);}
    @Test void bloqueiaEquipamentoIndisponivel(){User u=new User("A","a@e.com","x",Role.EMPLOYEE);Equipment e=mock(Equipment.class);when(users.findByEmailIgnoreCase(anyString())).thenReturn(Optional.of(u));when(loans.hasOverdueLoan(anyString(),any())).thenReturn(false);when(equipments.findById(1L)).thenReturn(Optional.of(e));when(e.getStatus()).thenReturn(EquipmentStatus.LOANED);assertThrows(RuntimeException.class,()->service.create(1L,"a@e.com"));}
    @Test void devolveEmprestimoDoProprietario(){Loan loan=mock(Loan.class);User u=new User("A","a@e.com","x",Role.EMPLOYEE);Equipment e=mock(Equipment.class);when(loans.findById(1L)).thenReturn(Optional.of(loan));when(loan.getEmployee()).thenReturn(u);when(loan.getStatus()).thenReturn(LoanStatus.ACTIVE);when(loan.getEquipment()).thenReturn(e);assertSame(loan,service.returnLoan(1L,"a@e.com"));verify(loan).returnLoan(any());verify(e).makeAvailable();}
    @Test void impedeDevolucaoPorOutroUsuario(){Loan loan=mock(Loan.class);when(loans.findById(1L)).thenReturn(Optional.of(loan));when(loan.getEmployee()).thenReturn(new User("A","a@e.com","x",Role.EMPLOYEE));assertThrows(RuntimeException.class,()->service.returnLoan(1L,"b@e.com"));verify(loan,never()).returnLoan(any());}
}
