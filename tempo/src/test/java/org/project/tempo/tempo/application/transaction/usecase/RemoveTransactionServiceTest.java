package org.project.tempo.tempo.application.transaction.usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.project.tempo.tempo.domain.transaction.exception.FoundException;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionStoragePort;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RemoveTransactionServiceTest {

    @Mock
    private TransactionStoragePort storage;

    @InjectMocks
    private RemoveTransactionService service;

    @Test
    void execute_whenExists_shouldRemove() {
        when(storage.exists(1)).thenReturn(true);
        service.execute(1);
        verify(storage).remove(1);
    }

    @Test
    void execute_whenNotFound_shouldThrowFoundException() {
        when(storage.exists(99)).thenReturn(false);

        assertThatThrownBy(() -> service.execute(99))
                .isInstanceOf(FoundException.class)
                .hasMessageContaining("99");

        verify(storage, never()).remove(any());
    }
}
