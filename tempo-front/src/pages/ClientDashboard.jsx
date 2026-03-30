import { useState } from "react";
import TransactionForm from "../features/transactions/components/TransactionForm";
import TransactionList from "../features/transactions/components/TransactionList";
import { useTransactionStore } from "../features/transactions/hooks/UseTransaction.js";

export default function ClientDashboard() {
  const {
    transactionList: transactionRecords,
    isLoading: isFetching,
    saveTransaction: createTransaction,
    editTransaction,
    removeTransaction,
  } = useTransactionStore();

  const [isFormVisible, setFormVisibility] = useState(false);
  const [formError, setFormError] = useState(null);
  const [editingTransaction, setEditingTransaction] = useState(null);

  const handleCreateTransaction = async (payload) => {
    try {
      await createTransaction(payload);
      setFormVisibility(false);
      setFormError(null);
    } catch (err) {
      const errorMessage = err.response?.data?.data;
      setFormError(errorMessage);
    }
  };

  const handleEditTransaction = async (payload) => {
    try {
      await editTransaction(editingTransaction.id, payload);
      setEditingTransaction(null);
      setFormError(null);
    } catch (err) {
      const errorMessage = err.response?.data?.data;
      setFormError(errorMessage);
    }
  };

  const handleDeleteTransaction = async (id) => {
    if (!window.confirm("¿Deseas eliminar esta transacción?")) return;
    try {
      await removeTransaction(id);
    } catch (err) {
      console.error("Error al eliminar:", err);
    }
  };

  return (
    <div className="container">
      <h1>Lista de transacciones</h1>

      <div className="new-transaction-container">
        <button
          className="btn-primary"
          onClick={() => { setFormVisibility(true); setEditingTransaction(null); }}
        >
          + Nueva Transacción
        </button>
      </div>

      {isFetching ? (
        <p>Cargando...</p>
      ) : (
        <TransactionList
          transactionItems={transactionRecords}
          onEdit={(record) => { setEditingTransaction(record); setFormError(null); }}
          onDelete={handleDeleteTransaction}
        />
      )}

      {isFormVisible && (
        <TransactionForm
          onSubmit={handleCreateTransaction}
          onClose={() => setFormVisibility(false)}
          error={formError}
        />
      )}

      {editingTransaction && (
        <TransactionForm
          onSubmit={handleEditTransaction}
          onClose={() => setEditingTransaction(null)}
          error={formError}
          initialData={editingTransaction}
        />
      )}
    </div>
  );
}
