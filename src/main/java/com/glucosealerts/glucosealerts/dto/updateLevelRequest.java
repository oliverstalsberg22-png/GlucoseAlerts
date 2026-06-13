package com.glucosealerts.glucosealerts.dto;

import lombok.Data;

@Data
public class updateLevelRequest {
    private int highGlucose;
    private int lowGlucose;
}
