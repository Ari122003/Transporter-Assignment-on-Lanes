package com.transporter.assignment.on.lanes.Repository;

import com.transporter.assignment.on.lanes.Entity.Lane;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LaneRepository extends JpaRepository<Lane, Long> {
}
