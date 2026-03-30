package org.project.tempo.tempo.domain.transaction.port.in;

import org.project.tempo.tempo.domain.transaction.model.Transaction;

public interface ModifyTransactionPort {

    Transaction execute(Integer id, Transaction transaction);

}
