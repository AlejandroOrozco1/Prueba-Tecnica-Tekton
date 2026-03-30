package org.project.tempo.tempo.domain.transaction.port.in;

import org.project.tempo.tempo.domain.transaction.model.Transaction;

import java.util.List;

public interface ListTransactionsPort {

    List<Transaction> execute();

}
