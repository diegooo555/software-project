package co.edu.uptc.villa_libertad.modules.payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {
    private String idPayment;
    private BigDecimal amount;
    private LocalDateTime paymentDate;
    private PaymentMethod method;
    private PaymentState state;
    private String transactionReference;

    
    public void approve() {
        this.state = PaymentState.APROBADO;
    }

    public void reject() {
        this.state = PaymentState.RECHAZADO;
    }

    public void cancel() {
        this.state = PaymentState.CANCELADO;
    }

    public void reimburse() {
        this.state = PaymentState.REEMBOLSADO;
    }

    public boolean isSuccessful() {
        return this.state == PaymentState.APROBADO;
    }
}
