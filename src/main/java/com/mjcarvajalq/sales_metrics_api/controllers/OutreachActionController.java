package com.mjcarvajalq.sales_metrics_api.controllers;

import com.mjcarvajalq.sales_metrics_api.dto.CreateOutreachActionRequest;
import com.mjcarvajalq.sales_metrics_api.dto.CreateOutreachActionResponse;
import com.mjcarvajalq.sales_metrics_api.dto.OutreachActionResponse;
import com.mjcarvajalq.sales_metrics_api.dto.OutreachActionDetailResponse;
import com.mjcarvajalq.sales_metrics_api.services.OutreachActionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/actions")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Outreach Actions", description = "Manage sales outreach actions")
public class OutreachActionController {

    private final OutreachActionService outreachActionService;

    @Operation(summary = "Create an outreach action")
    @PostMapping
    public ResponseEntity<CreateOutreachActionResponse> createAction(@Valid @RequestBody CreateOutreachActionRequest request){
        log.info("Creating outreach action for user: {}", request.getUserId());
        CreateOutreachActionResponse response = outreachActionService.saveAction(request);
        log.info("Successfully created outreach action with ID: {}", response.getId());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all outreach actions")
    @GetMapping
    public ResponseEntity<List<OutreachActionResponse>> getAllActions() {
        List<OutreachActionResponse> actions = outreachActionService.getAllActions();
        return ResponseEntity.ok(actions);
    }

    @Operation(summary = "Get outreach action by ID")
    @GetMapping("/{id}")
    public ResponseEntity<OutreachActionDetailResponse> getActionById(@PathVariable Long id) {
        log.info("Fetching outreach action with ID: {}", id);
        OutreachActionDetailResponse response = outreachActionService.getActionById(id);
        return ResponseEntity.ok(response);
    }

}

