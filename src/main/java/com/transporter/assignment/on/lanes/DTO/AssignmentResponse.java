package com.transporter.assignment.on.lanes.DTO;

import java.util.List;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@AllArgsConstructor
@Data
@Builder

public class AssignmentResponse {

    private String status;
    private int totalCost;

    private List<Map<String, Object>> assignments;

    private List<Long> selectedTransporters;

}
