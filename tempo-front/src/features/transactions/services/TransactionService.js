import axiosClient from "../../../api/axiosClient";

export const getTransactions = () =>
  axiosClient.get("/transaction");

export const createTransaction = (data) =>
  axiosClient.post("/transaction", data);

export const updateTransaction = (id, data) =>
  axiosClient.put(`/transaction/${id}`, data);

export const deleteTransaction = (id) =>
  axiosClient.delete(`/transaction/${id}`);
