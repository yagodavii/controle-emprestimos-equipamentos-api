package br.com.emprestimos.equipamentos.domain;

import jakarta.persistence.*;

@Entity @Table(name="equipments", uniqueConstraints=@UniqueConstraint(name="uk_equipment_patrimony", columnNames="patrimony"))
public class Equipment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(nullable=false) private String patrimony;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private EquipmentStatus status=EquipmentStatus.AVAILABLE;
    protected Equipment() {}
    public Equipment(String name,String patrimony){this.name=name;this.patrimony=patrimony;}
    public Long getId(){return id;} public String getName(){return name;} public String getPatrimony(){return patrimony;} public EquipmentStatus getStatus(){return status;}
    public void loan(){if(status!=EquipmentStatus.AVAILABLE) throw new IllegalStateException("Equipamento indisponível");status=EquipmentStatus.LOANED;}
    public void makeAvailable(){status=EquipmentStatus.AVAILABLE;}
}
