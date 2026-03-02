package com.mjcarvajalq.sales_metrics_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "Detailed view of an outreach action")
public class OutreachActionDetailResponse {

    @Schema(description = "ID of the action", example = "1")
    private Long id;

    @Schema(description = "ID of the user who performed the action", example = "1")
    private Long userId;

    @Schema(description = "Name of the user who performed the action", example = "Majo")
    private String userName;

    @Schema(description = "Type of outreach action", example = "EMAIL")
    private String type;

    @Schema(description = "Date and time the action was performed", example = "2025-07-04T10:30:00")
    private LocalDateTime dateTime;

    @Schema(description = "Optional notes about the action", example = "Follow-up email sent to prospect")
    private String notes;

    @Schema(description = "Timestamp when the record was created", example = "2025-07-04T10:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Timestamp when the record was last updated", example = "2025-07-04T10:30:00")
    private LocalDateTime updatedAt;

}
