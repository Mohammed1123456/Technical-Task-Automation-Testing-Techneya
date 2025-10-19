package com.techneya.web.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionPackage {
    private String name;
    private String type;
    private String price;
    private String currency;
    private String country;
}

