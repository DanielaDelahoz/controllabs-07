package com.sena.controllabs.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "equipment")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class EquipmentEntity {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "placa_sena", nullable = false, unique = true, length = 50)
    private String placaSena;

    @Column(name = "codigo_activo", nullable = false, unique = true, length = 100)
    private String codigoActivo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EquipmentType tipo;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private RoomEntity room;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EquipmentStatus estado = EquipmentStatus.OPERATIVO;

    public enum EquipmentType { COMPUTADOR, MOUSE, TECLADO, CARGADOR, TELEVISOR, CONTROL_TV }
    public enum EquipmentStatus { OPERATIVO, MANTENIMIENTO, FUERA_DE_SERVICIO }
}
