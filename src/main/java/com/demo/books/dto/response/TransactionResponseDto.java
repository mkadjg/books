package com.demo.books.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionResponseDto {
    private Long id;
    private UserProfileResponseDto userProfile;
    private BookDetailResponseDto bookDetail;
    private BigDecimal totalPrice;
    private Integer quantity;
    private LocalDateTime transactionDate;
}
