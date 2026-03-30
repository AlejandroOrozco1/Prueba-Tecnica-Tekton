package org.project.tempo.tempo.application.transaction.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.ListTransactionsPort;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ListTransactionsService implements ListTransactionsPort {

    private final TransactionStoragePort storage;

    @Override
    public List<Transaction> execute() {
        return storage.fetchAll();
    }
}
