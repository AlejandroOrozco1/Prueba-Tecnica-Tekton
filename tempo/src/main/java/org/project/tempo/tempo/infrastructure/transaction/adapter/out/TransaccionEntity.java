package org.project.tempo.tempo.infrastructure.transaction.adapter.out;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "transaccion")
public class TransaccionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "monto")
    private int amount;
    @Column(name = "transaccion_comercial")
    private String transactionTrade;
    @Column(name = "nombre_tempista")
    private String nameTempista;
    @Column(name = "fecha_transaccion")
    private LocalDateTime transactionDate;

}
