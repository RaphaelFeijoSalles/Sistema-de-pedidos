package entities.enums;

public enum OrderStatus {
    PENDING_PAYMENT("Pagamento Pendente"),
    PROCESSING("Processando"),
    SHIPPED("Enviado"),
    DELIVERED("Entregue");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
