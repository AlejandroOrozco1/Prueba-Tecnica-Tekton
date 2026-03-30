package org.project.tempo.tempo.application.transaction.usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListTransactionsServiceTest {

    @Mock
    private TransactionStoragePort storage;

    @InjectMocks
    private ListTransactionsService service;

    @Test
    void execute_shouldReturnAllRecords() {
        List<Transaction> rows = List.of(
                new Transaction(1, 500, "Food", "Pedro", LocalDateTime.now().minusDays(1)),
                new Transaction(2, 1500, "Tech", "Ana", LocalDateTime.now().minusDays(2))
        );
        when(storage.fetchAll()).thenReturn(rows);

        List<Transaction> result = service.execute();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getNameTempista()).isEqualTo("Pedro");
        verify(storage).fetchAll();
    }

    @Test
    void execute_whenNoRecords_shouldReturnEmptyList() {
        when(storage.fetchAll()).thenReturn(List.of());
        assertThat(service.execute()).isEmpty();
    }
}
