package com.mjcarvajalq.sales_metrics_api.dto;

import com.mjcarvajalq.sales_metrics_api.model.ActionType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Request DTO for creating a new outreach action.
 * This separates the API contract from the internal data model.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for creating an outreach action")
public class CreateOutreachActionRequest {

    @Schema(description = "ID of the user performing the action", example = "1")
    @NotNull(message = "User ID is required")
    private Long userId;

    @Schema(description = "Type of outreach action", example = "EMAIL")
    @NotNull(message = "Action type is required")
    private ActionType type;

    @Schema(description = "Date and time the action was performed", example = "2025-07-04T10:30:00")
    @NotNull(message = "Date is required")
    private LocalDateTime dateTime;

    @Schema(description = "Optional notes about the action", example = "Follow-up email sent to prospect")
    private String notes;
}
