package org.project.tempo.tempo.application.transaction.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.project.tempo.tempo.domain.transaction.exception.FoundException;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.ModifyTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ModifyTransactionService implements ModifyTransactionPort {

    private final TransactionStoragePort storage;

    @Override
    public Transaction execute(Integer id, Transaction txn) {
        if (!storage.exists(id)) {
            throw new FoundException("Transacción con id " + id + " no encontrada");
        }
        return storage.merge(id, txn);
    }
}
