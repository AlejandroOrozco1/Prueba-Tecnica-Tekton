import { useQuery, useMutation, useQueryClient } from "@tanstack/react-query";
import {
  getTransactions,
  createTransaction,
  updateTransaction,
  deleteTransaction,
} from "../services/TransactionService.js";

const TRANSACTIONS_KEY = ["transactions"];

export const useTransactionStore = () => {
  const queryClient = useQueryClient();

  const { data, isLoading } = useQuery({
    queryKey: TRANSACTIONS_KEY,
    queryFn: async () => {
      const response = await getTransactions();
      return response.data.data;
    },
  });

  const saveMutation = useMutation({
    mutationFn: (payload) => createTransaction(payload),
    onSuccess: () => queryClient.invalidateQueries({ queryKey: TRANSACTIONS_KEY }),
  });

  const editMutation = useMutation({
    mutationFn: ({ id, payload }) => updateTransaction(id, payload),
    onSuccess: () => queryClient.invalidateQueries({ queryKey: TRANSACTIONS_KEY }),
  });

  const removeMutation = useMutation({
    mutationFn: (id) => deleteTransaction(id),
    onSuccess: () => queryClient.invalidateQueries({ queryKey: TRANSACTIONS_KEY }),
  });

  return {
    transactionList: data ?? [],
    isLoading,
    saveTransaction: (payload) => saveMutation.mutateAsync(payload),
    editTransaction: (id, payload) => editMutation.mutateAsync({ id, payload }),
    removeTransaction: (id) => removeMutation.mutateAsync(id),
  };
};

