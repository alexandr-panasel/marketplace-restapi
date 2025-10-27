package com.marketplace.marketrestapi.controler.dto;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@Data
@Builder
public class UserDto {

    private Long id;
    private String username;
    private String email;

}
