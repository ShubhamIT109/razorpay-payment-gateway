package com.shubham.razorpay.vault.entity;

import com.shubham.razorpay.common.enums.CardBrand;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vault_card")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VaultCard {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, length = 4)
    private String lastFour;
    @Column(nullable = false, length = 6)
    private String bin;
    @Column(nullable = false)
    private byte[] encryptedPan;
    @Column(nullable = false)
    private byte[] encryptedDek;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CardBrand brand;
    @Column(nullable = false)
    private String expiryMonth;
    @Column(nullable = false)
    private String expiryYear;
    @Column(nullable = false)
    private String cardHolderName;
    private LocalDateTime deletedAt;
}
