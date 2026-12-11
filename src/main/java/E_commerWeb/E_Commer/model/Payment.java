package E_commerWeb.E_Commer.model;

import E_commerWeb.E_Commer.basseEnity.BaseEntity;
import E_commerWeb.E_Commer.enums.PaymentStatus;
import E_commerWeb.E_Commer.enums.PaymentType;
import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;


    // Payment -> Customer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;


    // Payment -> Order
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "order_id",
            nullable = false,
            unique = true
    )
    private Order order;


    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private PaymentStatus status;

    @PrePersist
    protected void initializeStatus() {
        if (status == null) {
            status = PaymentStatus.PENDING;
        }
    }
}