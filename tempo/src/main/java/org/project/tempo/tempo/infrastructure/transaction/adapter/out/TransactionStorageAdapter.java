package org.project.tempo.tempo.infrastructure.transaction.adapter.out;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TransactionStorageAdapter implements TransactionStoragePort {

    private final TransactionJpaRepository jpaRepository;
    private final ObjectMapper mapper;

    @Override
    public Transaction persist(Transaction txn) {
        TransaccionEntity entity = mapper.convertValue(txn, TransaccionEntity.class);
        return mapper.convertValue(jpaRepository.save(entity), Transaction.class);
    }

    @Override
    public Transaction merge(Integer id, Transaction txn) {
        TransaccionEntity entity = mapper.convertValue(txn, TransaccionEntity.class);
        entity.setId(id);
        return mapper.convertValue(jpaRepository.save(entity), Transaction.class);
    }

    @Override
    public void remove(Integer id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Transaction findById(Integer id) {
        return jpaRepository.findById(id)
                .map(e -> mapper.convertValue(e, Transaction.class))
                .stream().iterator().next();
    }

    @Override
    public List<Transaction> fetchAll() {
        return jpaRepository.findAll()
                .stream()
                .map(e -> mapper.convertValue(e, Transaction.class))
                .toList();
    }

    @Override
    public boolean exists(Integer id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public long countByClient(String clientName) {
        return jpaRepository.countByNameTempista(clientName);
    }
}
