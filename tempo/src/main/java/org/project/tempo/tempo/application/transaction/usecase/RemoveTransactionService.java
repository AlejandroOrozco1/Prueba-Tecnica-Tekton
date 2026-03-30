package org.project.tempo.tempo.application.transaction.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.project.tempo.tempo.domain.transaction.exception.FoundException;
import org.project.tempo.tempo.domain.transaction.port.in.RemoveTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RemoveTransactionService implements RemoveTransactionPort {

    private final TransactionStoragePort storage;

    @Override
    public void execute(Integer id) {
        if (!storage.exists(id)) {
            throw new FoundException("Transacción con id " + id + " no encontrada");
        }
        storage.remove(id);
    }
}
