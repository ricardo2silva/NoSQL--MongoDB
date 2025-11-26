package com.ricardo.mongo_study.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClienteDTO {

    private String name;
    private String email;
}
