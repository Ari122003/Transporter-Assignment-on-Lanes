package com.transporter.assignment.on.lanes.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LaneDTO {
    private Long id;
    private String origin;
    private String destination;
}
