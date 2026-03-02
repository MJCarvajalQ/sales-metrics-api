package com.mjcarvajalq.sales_metrics_api.dto;

import com.mjcarvajalq.sales_metrics_api.model.ActionType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Summary of an outreach action")
public class OutreachActionResponse {

    @Schema(description = "ID of the user who performed the action", example = "1")
    private Long userId;

    @Schema(description = "Type of outreach action", example = "EMAIL")
    private ActionType type;

    @Schema(description = "Date and time the action was performed", example = "2025-07-04T10:30:00")
    private LocalDateTime dateTime;

    @Schema(description = "Optional notes about the action", example = "Follow-up email sent to prospect")
    private String notes;

}
