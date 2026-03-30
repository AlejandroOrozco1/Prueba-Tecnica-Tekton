package org.project.tempo.tempo.infrastructure.transaction.adapter.out;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TransactionJpaRepository extends CrudRepository<TransaccionEntity, Integer> {

    List<TransaccionEntity> findAll();

    boolean existsById(Integer id);

    long countByNameTempista(String nameTempista);

}
