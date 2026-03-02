package com.mjcarvajalq.sales_metrics_api.dto;

import com.mjcarvajalq.sales_metrics_api.model.ActionType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Response DTO for outreach action creation.
 * This provides a clean API response without exposing internal entity structure.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response payload after creating an outreach action")
public class CreateOutreachActionResponse {

    @Schema(description = "ID of the created action", example = "3")
    private Long id;

    @Schema(description = "ID of the user who performed the action", example = "1")
    private Long userId;

    @Schema(description = "Name of the user who performed the action", example = "Majo")
    private String userName;

    @Schema(description = "Type of outreach action", example = "EMAIL")
    private ActionType type;

    @Schema(description = "Date and time the action was performed", example = "2025-07-04T10:30:00")
    private LocalDateTime dateTime;

    @Schema(description = "Optional notes about the action", example = "Follow-up email sent to prospect")
    private String notes;

    @Schema(description = "Confirmation message", example = "Action created successfully")
    private String message;

}
