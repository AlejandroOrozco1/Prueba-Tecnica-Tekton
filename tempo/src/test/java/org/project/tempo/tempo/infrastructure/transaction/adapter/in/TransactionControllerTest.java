package org.project.tempo.tempo.infrastructure.transaction.adapter.in;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.ListTransactionsPort;
import org.project.tempo.tempo.domain.transaction.port.in.ModifyTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.in.RemoveTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.in.SaveTransactionPort;
import org.project.tempo.tempo.infrastructure.transaction.config.config.ThrottleFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        value = TransactionController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = ThrottleFilter.class
        )
)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private SaveTransactionPort savePort;

    @MockitoBean
    private ListTransactionsPort listPort;

    @MockitoBean
    private ModifyTransactionPort modifyPort;

    @MockitoBean
    private RemoveTransactionPort removePort;

    private static final LocalDateTime PAST_DATE = LocalDateTime.of(2024, 1, 15, 10, 0);

    @Test
    void POST_shouldReturnCreatedTransaction() throws Exception {
        String body = """
                {
                  "amount": 1000,
                  "transactionTrade": "Retail",
                  "nameTempista": "Juan",
                  "transactionDate": "2024-01-15T10:00:00"
                }
                """;
        Transaction saved = new Transaction(1, 1000, "Retail", "Juan", PAST_DATE);
        when(savePort.execute(any())).thenReturn(saved);

        mockMvc.perform(post("/api/v1/transaction")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void POST_withNegativeAmount_shouldReturn400() throws Exception {
        String body = """
                {
                  "amount": -100,
                  "transactionTrade": "Retail",
                  "nameTempista": "Juan",
                  "transactionDate": "2024-01-15T10:00:00"
                }
                """;

        mockMvc.perform(post("/api/v1/transaction")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void GET_shouldReturnTransactionList() throws Exception {
        List<Transaction> list = List.of(
                new Transaction(1, 500, "Food", "Pedro", PAST_DATE),
                new Transaction(2, 1500, "Tech", "Ana", PAST_DATE)
        );
        when(listPort.execute()).thenReturn(list);

        mockMvc.perform(get("/api/v1/transaction"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(2));
    }

    @Test
    void PUT_shouldReturnUpdatedTransaction() throws Exception {
        String body = """
                {
                  "amount": 2000,
                  "transactionTrade": "Tech",
                  "nameTempista": "Luis",
                  "transactionDate": "2024-01-15T10:00:00"
                }
                """;
        Transaction updated = new Transaction(1, 2000, "Tech", "Luis", PAST_DATE);
        when(modifyPort.execute(eq(1), any())).thenReturn(updated);

        mockMvc.perform(put("/api/v1/transaction/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.amount").value(2000));
    }

    @Test
    void DELETE_shouldReturn200() throws Exception {
        doNothing().when(removePort).execute(1);

        mockMvc.perform(delete("/api/v1/transaction/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200));
    }
}
