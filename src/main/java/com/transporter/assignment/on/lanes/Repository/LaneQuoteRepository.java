package com.transporter.assignment.on.lanes.Repository;

import com.transporter.assignment.on.lanes.Entity.LaneQuote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaneQuoteRepository extends JpaRepository<LaneQuote, Long> {
}
