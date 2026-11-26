package br.com.emprestimos.equipamentos.service;

import br.com.emprestimos.equipamentos.domain.Equipment;
import br.com.emprestimos.equipamentos.repository.EquipmentRepository;
import br.com.emprestimos.equipamentos.web.ApiDtos.EquipmentRequest;
import org.junit.jupiter.api.*; import org.mockito.*; import java.util.*;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;

class EquipmentServiceTest {
    @Mock EquipmentRepository repository; EquipmentService service;
    @BeforeEach void setup(){MockitoAnnotations.openMocks(this);service=new EquipmentService(repository);}
    @Test void criaEquipamento(){when(repository.existsByPatrimony("P-1")).thenReturn(false);when(repository.save(any())).thenAnswer(i->i.getArgument(0));Equipment e=service.create(new EquipmentRequest("Notebook","P-1"));assertEquals("P-1",e.getPatrimony());}
    @Test void rejeitaPatrimonioDuplicado(){when(repository.existsByPatrimony("P-1")).thenReturn(true);assertThrows(RuntimeException.class,()->service.create(new EquipmentRequest("Notebook","P-1")));}
    @Test void buscaEquipamento(){Equipment e=new Equipment("Notebook","P-1");when(repository.findById(1L)).thenReturn(Optional.of(e));assertSame(e,service.byId(1L));}
    @Test void erroEquipamentoAusente(){when(repository.findById(1L)).thenReturn(Optional.empty());assertThrows(RuntimeException.class,()->service.byId(1L));}
    @Test void excluiEquipamentoExistente(){Equipment e=new Equipment("Notebook","P-1");when(repository.findById(1L)).thenReturn(Optional.of(e));service.delete(1L);verify(repository).delete(e);}
}
