package br.com.emprestimos.equipamentos.service;

import br.com.emprestimos.equipamentos.domain.Equipment;
import br.com.emprestimos.equipamentos.exception.ApiExceptions;
import br.com.emprestimos.equipamentos.repository.EquipmentRepository;
import br.com.emprestimos.equipamentos.web.ApiDtos.EquipmentRequest;
import org.springframework.stereotype.Service;
import java.util.*;

@Service public class EquipmentService {
    private final EquipmentRepository equipments;
    public EquipmentService(EquipmentRepository equipments){this.equipments=equipments;}
    public Equipment create(EquipmentRequest r){if(equipments.existsByPatrimony(r.patrimony()))throw new ApiExceptions.Conflict("Patrimônio já cadastrado");return equipments.save(new Equipment(r.name(),r.patrimony()));}
    public List<Equipment> findAll(){return equipments.findAll();}
    public Equipment byId(Long id){return equipments.findById(id).orElseThrow(()->new ApiExceptions.NotFound("Equipamento não encontrado"));}
    public void delete(Long id){equipments.delete(byId(id));}
}
