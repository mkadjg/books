package com.demo.books.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ManageProfileRequestDto {
    private String username;
    private String email;
    private String fullName;
    private String address;
}
