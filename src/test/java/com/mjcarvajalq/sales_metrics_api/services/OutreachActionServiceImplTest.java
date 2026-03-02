package com.mjcarvajalq.sales_metrics_api.services;

import com.mjcarvajalq.sales_metrics_api.dto.CreateOutreachActionRequest;
import com.mjcarvajalq.sales_metrics_api.dto.CreateOutreachActionResponse;
import com.mjcarvajalq.sales_metrics_api.dto.OutreachActionDetailResponse;
import com.mjcarvajalq.sales_metrics_api.dto.OutreachActionResponse;
import com.mjcarvajalq.sales_metrics_api.exceptions.OutreachActionNotFoundException;
import com.mjcarvajalq.sales_metrics_api.exceptions.UserNotFoundException;
import com.mjcarvajalq.sales_metrics_api.mappers.OutreachActionMapper;
import com.mjcarvajalq.sales_metrics_api.model.ActionType;
import com.mjcarvajalq.sales_metrics_api.model.OutreachAction;
import com.mjcarvajalq.sales_metrics_api.model.User;
import com.mjcarvajalq.sales_metrics_api.repositories.OutreachActionRepository;
import com.mjcarvajalq.sales_metrics_api.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OutreachActionServiceImplTest {

    @Mock
    private OutreachActionRepository outreachActionRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private OutreachActionMapper outreachActionMapper;

    @InjectMocks
    private OutreachActionServiceImpl outreachActionService;

    private User testUser;
    private OutreachAction testAction;
    private CreateOutreachActionRequest testRequest;
    private LocalDateTime testDateTime;

    @BeforeEach
    void setUp() {
        testDateTime = LocalDateTime.of(2026, 2, 16, 10, 0);
        
        testUser = User.builder()
                .id(1L)
                .name("Test User")
                .email("test@example.com")
                .build();

        testAction = OutreachAction.builder()
                .id(1L)
                .type(ActionType.EMAIL)
                .dateTime(testDateTime)
                .notes("Test notes")
                .user(testUser)
                .build();

        testRequest = CreateOutreachActionRequest.builder()
                .userId(1L)
                .type(ActionType.EMAIL)
                .dateTime(testDateTime)
                .notes("Test notes")
                .build();
    }

    // ==================== saveAction Tests ====================

    @Test
    @DisplayName("saveAction - Success: Creates action and returns response")
    void saveAction_Success_ReturnsCreateResponse() {
        CreateOutreachActionResponse expectedResponse = CreateOutreachActionResponse.builder()
                .id(1L)
                .userId(1L)
                .userName("Test User")
                .type(ActionType.EMAIL)
                .dateTime(testDateTime)
                .notes("Test notes")
                .message("Outreach action created successfully")
                .build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(outreachActionMapper.toEntity(testRequest, testUser)).thenReturn(testAction);
        when(outreachActionRepository.save(testAction)).thenReturn(testAction);
        when(outreachActionMapper.mapToCreateResponse(testAction)).thenReturn(expectedResponse);

        CreateOutreachActionResponse result = outreachActionService.saveAction(testRequest);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getUserId()).isEqualTo(1L);
        assertThat(result.getMessage()).isEqualTo("Outreach action created successfully");

        verify(userRepository).findById(1L);
        verify(outreachActionMapper).toEntity(testRequest, testUser);
        verify(outreachActionRepository).save(testAction);
        verify(outreachActionMapper).mapToCreateResponse(testAction);
    }

    @Test
    @DisplayName("saveAction - Null request: Throws IllegalArgumentException")
    void saveAction_NullRequest_ThrowsIllegalArgumentException() {
        assertThatThrownBy(() -> outreachActionService.saveAction(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("CreateOutreachActionRequest cannot be null");

        verifyNoInteractions(userRepository, outreachActionRepository, outreachActionMapper);
    }

    @Test
    @DisplayName("saveAction - User not found: Throws UserNotFoundException")
    void saveAction_UserNotFound_ThrowsUserNotFoundException() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> outreachActionService.saveAction(testRequest))
                .isInstanceOf(UserNotFoundException.class)
                .hasMessageContaining("1");

        verify(userRepository).findById(1L);
        verifyNoInteractions(outreachActionMapper);
        verifyNoInteractions(outreachActionRepository);
    }

    // ==================== getAllActions Tests ====================

    @Test
    @DisplayName("getAllActions - Success: Returns list of action responses")
    void getAllActions_ReturnsListOfResponses() {
        OutreachAction action2 = OutreachAction.builder()
                .id(2L)
                .type(ActionType.MEETING)
                .dateTime(testDateTime.plusDays(1))
                .user(testUser)
                .build();

        List<OutreachAction> actions = List.of(testAction, action2);

        OutreachActionResponse response1 = OutreachActionResponse.builder()
                .userId(1L)
                .type(ActionType.EMAIL)
                .dateTime(testDateTime)
                .notes("Test notes")
                .build();

        OutreachActionResponse response2 = OutreachActionResponse.builder()
                .userId(1L)
                .type(ActionType.MEETING)
                .dateTime(testDateTime.plusDays(1))
                .build();

        when(outreachActionRepository.findAll()).thenReturn(actions);
        when(outreachActionMapper.toResponse(testAction)).thenReturn(response1);
        when(outreachActionMapper.toResponse(action2)).thenReturn(response2);

        List<OutreachActionResponse> result = outreachActionService.getAllActions();

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getType()).isEqualTo(ActionType.EMAIL);
        assertThat(result.get(1).getType()).isEqualTo(ActionType.MEETING);

        verify(outreachActionRepository).findAll();
        verify(outreachActionMapper, times(2)).toResponse(any(OutreachAction.class));
    }

    @Test
    @DisplayName("getAllActions - Empty: Returns empty list")
    void getAllActions_EmptyList_ReturnsEmptyList() {
        when(outreachActionRepository.findAll()).thenReturn(Collections.emptyList());

        List<OutreachActionResponse> result = outreachActionService.getAllActions();

        assertThat(result).isEmpty();

        verify(outreachActionRepository).findAll();
        verifyNoInteractions(outreachActionMapper);
    }

    // ==================== getActionsByUserId Tests ====================

    @Test
    @DisplayName("getActionsByUserId - Success: Returns filtered actions for user")
    void getActionsByUserId_ReturnsFilteredActions() {
        List<OutreachAction> userActions = List.of(testAction);

        OutreachActionResponse expectedResponse = OutreachActionResponse.builder()
                .userId(1L)
                .type(ActionType.EMAIL)
                .dateTime(testDateTime)
                .notes("Test notes")
                .build();

        when(outreachActionRepository.findByUserId(1L)).thenReturn(userActions);
        when(outreachActionMapper.toResponse(testAction)).thenReturn(expectedResponse);

        List<OutreachActionResponse> result = outreachActionService.getActionsByUserId(1L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getUserId()).isEqualTo(1L);
        assertThat(result.get(0).getType()).isEqualTo(ActionType.EMAIL);

        verify(outreachActionRepository).findByUserId(1L);
        verify(outreachActionMapper).toResponse(testAction);
    }

    // ==================== getActionById Tests ====================

    @Test
    @DisplayName("getActionById - Success: Returns action detail response")
    void getActionById_Success_ReturnsDetailResponse() {
        OutreachActionDetailResponse expectedResponse = OutreachActionDetailResponse.builder()
                .id(1L)
                .type("EMAIL")
                .dateTime(testDateTime)
                .notes("Test notes")
                .build();

        when(outreachActionRepository.findById(1L)).thenReturn(Optional.of(testAction));
        when(outreachActionMapper.mapToDetailResponse(testAction)).thenReturn(expectedResponse);

        OutreachActionDetailResponse result = outreachActionService.getActionById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getType()).isEqualTo("EMAIL");

        verify(outreachActionRepository).findById(1L);
        verify(outreachActionMapper).mapToDetailResponse(testAction);
    }

    @Test
    @DisplayName("getActionById - Not found: Throws OutreachActionNotFoundException")
    void getActionById_NotFound_ThrowsOutreachActionNotFoundException() {
        when(outreachActionRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> outreachActionService.getActionById(99L))
                .isInstanceOf(OutreachActionNotFoundException.class)
                .hasMessageContaining("99");

        verify(outreachActionRepository).findById(99L);
        verifyNoInteractions(outreachActionMapper);
    }
}
