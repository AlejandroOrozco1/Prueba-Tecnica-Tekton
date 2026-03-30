import { useState } from "react";
import { validateTransactionFields } from "../Validators.js";

export default function TransactionForm({ onSubmit, onClose, error, initialData }) {
  const [transactionData, setTransactionData] = useState({
    nameTempista: initialData?.nameTempista ?? "",
    transactionTrade: initialData?.transactionTrade ?? "",
    amount: initialData?.amount ?? "",
    transactionDate: initialData?.transactionDate
      ? initialData.transactionDate.slice(0, 16)
      : "",
  });

  const [validationErrors, setValidationErrors] = useState({});

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setTransactionData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleFormSubmit = (e) => {
    e.preventDefault();

    const errorsFound = validateTransactionFields(transactionData);
    setValidationErrors(errorsFound);

    if (Object.keys(errorsFound).length === 0) {
      onSubmit({
        ...transactionData,
        amount: Number(transactionData.amount),
      });
    }
  };

  return (
    <div className="modal-overlay">
      <div className="modal">
        <h3>{initialData ? "Editar Transacción" : "Nueva Transacción"}</h3>

        <form onSubmit={handleFormSubmit}>
          <div>
            <input
              name="nameTempista"
              placeholder="Nombre del Tempista"
              value={transactionData.nameTempista}
              onChange={handleInputChange}
            />
            {validationErrors.nameTempista && (
              <span className="error">{validationErrors.nameTempista}</span>
            )}
          </div>

          <div>
            <input
              name="transactionTrade"
              placeholder="Tipo de transacción"
              value={transactionData.transactionTrade}
              onChange={handleInputChange}
            />
            {validationErrors.transactionTrade && (
              <span className="error">
                {validationErrors.transactionTrade}
              </span>
            )}
          </div>

          <div>
            <input
              name="amount"
              type="number"
              placeholder="Monto"
              value={transactionData.amount}
              onChange={handleInputChange}
            />
            {validationErrors.amount && (
              <span className="error">{validationErrors.amount}</span>
            )}
          </div>

          <div>
            <input
              name="transactionDate"
              type="datetime-local"
              value={transactionData.transactionDate}
              onChange={handleInputChange}
            />
            {(validationErrors.transactionDate || error?.transactionDate) && (
              <span className="error">
                {validationErrors.transactionDate || error?.transactionDate}
              </span>
            )}
          </div>

          <div className="modal-actions">
            <button
              type="button"
              className="btn-secondary"
              onClick={onClose}
            >
              Cancelar
            </button>
            <button type="submit" className="btn-primary">
              Guardar
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}