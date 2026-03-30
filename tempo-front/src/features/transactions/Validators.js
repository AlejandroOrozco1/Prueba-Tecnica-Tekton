export const validateTransactionFields = (formData) => {
  const validationMap = {};

  if (!formData.nameTempista || formData.nameTempista.trim().length < 3) {
    validationMap.nameTempista =
      "El nombre del tempista es obligatorio (mín. 3 caracteres)";
  }

  if (
    !formData.transactionTrade ||
    formData.transactionTrade.trim().length < 3
  ) {
    validationMap.transactionTrade =
      "El tipo de transacción debe tener al menos 3 caracteres";
  }

  if (!formData.amount || Number(formData.amount) <= 0) {
    validationMap.amount = "El monto debe ser mayor a 0";
  }

  if (!formData.transactionDate) {
    validationMap.transactionDate =
      "La fecha de la transacción es obligatoria";
  }

  return validationMap;
};