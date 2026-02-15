package com.transporter.assignment.on.lanes.Controllers;

import com.transporter.assignment.on.lanes.DTO.ApiResponse;
import com.transporter.assignment.on.lanes.DTO.AssignmentRequest;
import com.transporter.assignment.on.lanes.DTO.AssignmentResponse;
import com.transporter.assignment.on.lanes.DTO.InsertRequest;
import com.transporter.assignment.on.lanes.Service.TransporterAssignmentService;

import lombok.RequiredArgsConstructor;

import org.springframework.expression.spel.ast.Assign;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transporters")
@RequiredArgsConstructor
public class TransporterController {

    private final TransporterAssignmentService transporterAssignmentService;

    @PostMapping("/input")
    public ResponseEntity<ApiResponse> saveInputData(@RequestBody InsertRequest request) {
        transporterAssignmentService.saveInputData(request);
        ApiResponse response = ApiResponse.builder()
                .status("success")
                .message("Input data saved successfully.")
                .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/assignment")
    public ResponseEntity<AssignmentResponse> AssignmentController(@RequestBody AssignmentRequest request) {
        AssignmentResponse response = transporterAssignmentService.generateAssignment(request.getMaxTransporters());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
