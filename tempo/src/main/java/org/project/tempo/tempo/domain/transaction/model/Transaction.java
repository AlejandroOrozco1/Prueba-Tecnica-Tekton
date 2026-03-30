package org.project.tempo.tempo.domain.transaction.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Transaction {

    private Integer id;
    private Integer amount;
    private String transactionTrade;
    private String nameTempista;
    private LocalDateTime transactionDate;

}
