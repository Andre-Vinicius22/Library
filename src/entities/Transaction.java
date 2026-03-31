package entities;

public class Transaction {

        private String transactionId;
        private double value;
        private String status;

        public Transaction(String transactionId, double value) {
            this.transactionId = transactionId;
            this.status = "Pendente";

            if (value > 0) {
                this.value = value;
            } else {
                this.value = 0;
                System.out.println("Erro: O valor da transação deve ser maior que zero. Definido como 0.0.");
            }
        }

        public void processPayment(double availableLimit) {
            if (this.value > 0 && this.value <= availableLimit) {
                this.status = "Aprovada";
                System.out.println("Pagamento de R$ " + this.value + " aprovado com sucesso!");
            } else {
                this.status = "Recusada";
                System.out.println("Pagamento recusado. Valor excede o limite ou é inválido.");
            }
        }

        public String getStatus() { return status; }

        public double getValue() { return value; }

        public String getTransactionId() { return transactionId; }
    }