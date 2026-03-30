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
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ModifyTransactionServiceTest {

    @Mock
    private TransactionStoragePort storage;

    @InjectMocks
    private ModifyTransactionService service;

    @Test
    void execute_whenExists_shouldReturnMerged() {
        Transaction input = new Transaction(null, 2000, "Tech", "Luis", LocalDateTime.now().minusDays(1));
        Transaction merged = new Transaction(1, 2000, "Tech", "Luis", input.getTransactionDate());

        when(storage.exists(1)).thenReturn(true);
        when(storage.merge(eq(1), any())).thenReturn(merged);

        Transaction result = service.execute(1, input);

        assertThat(result.getAmount()).isEqualTo(2000);
        verify(storage).merge(1, input);
    }

    @Test
    void execute_whenNotFound_shouldThrowFoundException() {
        Transaction input = new Transaction(null, 500, "Food", "Maria", LocalDateTime.now().minusDays(1));
        when(storage.exists(99)).thenReturn(false);

        assertThatThrownBy(() -> service.execute(99, input))
                .isInstanceOf(FoundException.class)
                .hasMessageContaining("99");

        verify(storage, never()).merge(any(), any());
    }
}
