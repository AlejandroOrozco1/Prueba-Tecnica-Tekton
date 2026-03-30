package org.project.tempo.tempo.domain.transaction.port.in;

import org.project.tempo.tempo.domain.transaction.model.Transaction;

public interface SaveTransactionPort {

    Transaction execute(Transaction transaction);

}
