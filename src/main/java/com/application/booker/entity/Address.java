package com.application.booker.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private String addressLine;
    private String addressArea;
    private String city;
    private String state;
    private String zipcode;
}
