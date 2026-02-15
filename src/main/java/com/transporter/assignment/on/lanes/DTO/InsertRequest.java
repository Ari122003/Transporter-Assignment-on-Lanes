package com.transporter.assignment.on.lanes.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InsertRequest {
    private List<LaneDTO> lanes;
    private List<TransporterDTO> transporters;
}
