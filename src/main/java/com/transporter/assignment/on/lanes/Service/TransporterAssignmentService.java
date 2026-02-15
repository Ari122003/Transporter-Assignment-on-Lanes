package com.transporter.assignment.on.lanes.Service;

import com.transporter.assignment.on.lanes.DTO.LaneDTO;
import com.transporter.assignment.on.lanes.DTO.LaneQuoteDTO;
import com.transporter.assignment.on.lanes.DTO.TransporterDTO;
import com.transporter.assignment.on.lanes.DTO.AssignmentResponse;
import com.transporter.assignment.on.lanes.DTO.InsertRequest;
import com.transporter.assignment.on.lanes.Entity.Lane;
import com.transporter.assignment.on.lanes.Entity.LaneQuote;
import com.transporter.assignment.on.lanes.Entity.Transporter;
import com.transporter.assignment.on.lanes.Repository.LaneRepository;
import com.transporter.assignment.on.lanes.Repository.TransporterRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TransporterAssignmentService {

    private final LaneRepository laneRepository;

    private final TransporterRepository transporterRepository;

    @Transactional
    public void saveInputData(InsertRequest request) {
        // Save lanes using builder pattern (let database auto-generate IDs)
        List<Lane> lanes = new ArrayList<>();
        for (LaneDTO laneDTO : request.getLanes()) {
            Lane lane = Lane.builder()
                    .origin(laneDTO.getOrigin())
                    .destination(laneDTO.getDestination())
                    .build();
            lanes.add(lane);
        }
        laneRepository.saveAll(lanes);

        // Save transporters with lane quotes using builder pattern
        List<Transporter> transporters = new ArrayList<>();
        for (TransporterDTO transporterDTO : request.getTransporters()) {
            // Create lane quotes for this transporter
            List<LaneQuote> laneQuotes = new ArrayList<>();

            // Create transporter without ID (database will auto-generate)
            Transporter transporter = Transporter.builder()
                    .name(transporterDTO.getName())
                    .build();

            for (LaneQuoteDTO quoteDTO : transporterDTO.getLaneQuotes()) {
                LaneQuote laneQuote = LaneQuote.builder()
                        .laneId(quoteDTO.getLaneId())
                        .quote(quoteDTO.getQuote())
                        .transporter(transporter)
                        .build();
                laneQuotes.add(laneQuote);
            }

            transporter.setLaneQuotes(laneQuotes);
            transporters.add(transporter);
        }
        transporterRepository.saveAll(transporters);
    }

    public AssignmentResponse generateAssignment(int maxTransporters) {
        List<Lane> lanes = laneRepository.findAll();
        List<Transporter> transporters = transporterRepository.findAllWithLaneQuotes();

        int n = transporters.size();
        AssignmentResponse bestResponse = null;

        // Iterate all subsets using bitmask
        for (int mask = 1; mask < (1 << n); mask++) {

            int transporterCount = Integer.bitCount(mask);

            if (transporterCount > maxTransporters)
                continue;

            int totalCost = 0;
            List<Map<String, Object>> assignments = new ArrayList<>();
            List<Long> selectedTransporters = new ArrayList<>();
            boolean valid = true;

            // Collect selected transporters
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    selectedTransporters.add(transporters.get(i).getId());
                }
            }

            for (Lane lane : lanes) {

                Double minQuote = Double.MAX_VALUE;
                Long bestTransporterId = null;

                for (int i = 0; i < n; i++) {

                    if ((mask & (1 << i)) != 0) {

                        Transporter transporter = transporters.get(i);

                        for (LaneQuote quote : transporter.getLaneQuotes()) {
                            if (quote.getLaneId().equals(lane.getId())) {

                                if (quote.getQuote() < minQuote) {
                                    minQuote = quote.getQuote();
                                    bestTransporterId = transporter.getId();
                                }
                            }
                        }
                    }
                }

                if (bestTransporterId == null) {
                    valid = false;
                    break;
                }

                totalCost += minQuote.intValue();

                Map<String, Object> assignment = new HashMap<>();
                assignment.put("laneId", lane.getId());
                assignment.put("transporterId", bestTransporterId);
                assignments.add(assignment);
            }

            if (!valid)
                continue;

            if (bestResponse == null
                    || totalCost < bestResponse.getTotalCost()
                    || (totalCost == bestResponse.getTotalCost()
                            && transporterCount > bestResponse.getSelectedTransporters().size())) {

                bestResponse = AssignmentResponse.builder()
                        .status("success")
                        .totalCost(totalCost)
                        .assignments(assignments)
                        .selectedTransporters(selectedTransporters)
                        .build();
            }
        }

        return bestResponse;

    }
}
