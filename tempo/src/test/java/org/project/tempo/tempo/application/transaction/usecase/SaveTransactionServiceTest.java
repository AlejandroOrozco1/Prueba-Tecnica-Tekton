package org.project.tempo.tempo.application.transaction.usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.project.tempo.tempo.domain.transaction.exception.FoundException;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SaveTransactionServiceTest {

    @Mock
    private TransactionStoragePort storage;

    @InjectMocks
    private SaveTransactionService service;

    private static final LocalDateTime PAST = LocalDateTime.now().minusDays(1);

    @Test
    void execute_shouldPersistAndReturnTransaction() {
        Transaction input = new Transaction(null, 1000, "Retail", "Juan", PAST);
        Transaction persisted = new Transaction(1, 1000, "Retail", "Juan", PAST);
        when(storage.countByClient("Juan")).thenReturn(0L);
        when(storage.persist(any())).thenReturn(persisted);

        Transaction result = service.execute(input);

        assertThat(result.getId()).isEqualTo(1);
        assertThat(result.getAmount()).isEqualTo(1000);
        verify(storage).persist(input);
    }

    @Test
    void execute_whenClientLimitReached_shouldThrowFoundException() {
        Transaction input = new Transaction(null, 500, "Food", "Carlos", PAST);
        when(storage.countByClient("Carlos")).thenReturn(100L);

        assertThatThrownBy(() -> service.execute(input))
                .isInstanceOf(FoundException.class);
        verify(storage, never()).persist(any());
    }

    @Test
    void execute_whenStorageFails_shouldThrowInternalException() {
        Transaction input = new Transaction(null, 500, "Food", "Maria", PAST);
        when(storage.countByClient("Maria")).thenReturn(0L);
        when(storage.persist(any())).thenThrow(new RuntimeException("DB error"));

        assertThrows(
                org.apache.logging.log4j.util.InternalException.class,
                () -> service.execute(input)
        );
    }
}
