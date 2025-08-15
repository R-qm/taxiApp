package com.example.taxiApp.models.dto.request;

import lombok.Data;

@Data
public class OrderRequest {
    String startLocation;
    String endLocation;
    String tariffName;

}
