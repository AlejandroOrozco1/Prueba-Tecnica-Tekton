package org.project.tempo.tempo.domain.transaction.port.out;

import org.project.tempo.tempo.domain.transaction.model.Transaction;

import java.util.List;

public interface TransactionStoragePort {

    Transaction persist(Transaction transaction);

    Transaction merge(Integer id, Transaction transaction);

    void remove(Integer id);

    Transaction findById(Integer id);

    List<Transaction> fetchAll();

    boolean exists(Integer id);

    long countByClient(String clientName);

}
