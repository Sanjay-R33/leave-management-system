package com.team.leave_management_system.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "leave_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long lId;

    private Long uId;

    private LocalDateTime start;

    private LocalDateTime end;

    @Column(length = 500)
    private String reason;

    private String status;

    private Long managerId;

    private LocalDateTime approvedAt;
}
