package org.project.tempo.tempo.infrastructure.transaction.adapter.in;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.ListTransactionsPort;
import org.project.tempo.tempo.domain.transaction.port.in.ModifyTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.in.RemoveTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.in.SaveTransactionPort;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.ApiResponse;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.EditTransactionRequest;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.NewTransactionRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/transaction")
public class TransactionController {

    private final SaveTransactionPort savePort;
    private final ListTransactionsPort listPort;
    private final ModifyTransactionPort modifyPort;
    private final RemoveTransactionPort removePort;
    private final ObjectMapper mapper;

    @PostMapping
    public ResponseEntity<Object> create(@RequestBody @Valid NewTransactionRequest request) {
        Transaction txn = mapper.convertValue(request, Transaction.class);
        return ResponseEntity.ok(new ApiResponse(200, savePort.execute(txn)));
    }

    @GetMapping
    public ResponseEntity<Object> list() {
        return ResponseEntity.ok(new ApiResponse(200, listPort.execute()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(
            @PathVariable Integer id,
            @RequestBody @Valid EditTransactionRequest request) {
        Transaction txn = mapper.convertValue(request, Transaction.class);
        return ResponseEntity.ok(new ApiResponse(200, modifyPort.execute(id, txn)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Integer id) {
        removePort.execute(id);
        return ResponseEntity.ok(new ApiResponse(200, "Transacción eliminada correctamente"));
    }
}
