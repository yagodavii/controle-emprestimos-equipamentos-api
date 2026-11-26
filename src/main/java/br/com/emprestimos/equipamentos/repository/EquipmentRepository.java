package br.com.emprestimos.equipamentos.repository;
import br.com.emprestimos.equipamentos.domain.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface EquipmentRepository extends JpaRepository<Equipment,Long>{Optional<Equipment> findByPatrimony(String patrimony);boolean existsByPatrimony(String patrimony);}
