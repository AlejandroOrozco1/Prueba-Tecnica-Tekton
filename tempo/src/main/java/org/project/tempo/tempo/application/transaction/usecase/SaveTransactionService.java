package org.project.tempo.tempo.application.transaction.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.InternalException;
import org.project.tempo.tempo.domain.transaction.exception.FoundException;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.SaveTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SaveTransactionService implements SaveTransactionPort {

    private static final int CLIENT_TRANSACTION_LIMIT = 100;

    private final TransactionStoragePort storage;

    @Override
    public Transaction execute(Transaction txn) {
        long existing = storage.countByClient(txn.getNameTempista());
        if (existing >= CLIENT_TRANSACTION_LIMIT) {
            throw new FoundException(
                    "El Tenpista '" + txn.getNameTempista() + "' alcanzó el límite de " + CLIENT_TRANSACTION_LIMIT + " transacciones"
            );
        }
        try {
            return storage.persist(txn);
        } catch (Exception ex) {
            throw new InternalException("Error inesperado al guardar la transacción");
        }
    }
}
