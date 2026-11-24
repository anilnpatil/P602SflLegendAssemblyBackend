package com.SflLegendAssembly.services.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.SflLegendAssembly.dtos.LiveMachineStatus;

class OverallReportServiceImplTest {

  @Test
  void usesThe50BMachineRowForCompletionMetadata() {
    JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
    LiveMachineStatus completionMachine = mock(LiveMachineStatus.class);
    LocalDateTime completionTime = LocalDateTime.of(2026, 11, 12, 9, 30);
    when(completionMachine.barcode()).thenReturn("PART-123");
    when(completionMachine.machineCode()).thenReturn("50B-RH");
    when(completionMachine.shift()).thenReturn(2);
    when(completionMachine.cycleStartTime()).thenReturn(completionTime);
    when(completionMachine.finalStatus()).thenReturn(1);
    when(jdbcTemplate.query(
        anyString(),
        org.mockito.ArgumentMatchers.<RowMapper<LiveMachineStatus>>any(),
        any(Object[].class)))
        .thenReturn(List.of(completionMachine));

    var rows = new OverallReportServiceImpl(jdbcTemplate).findCompletedComponents(
        "RH", null, LocalDate.of(2026, 11, 12), LocalDate.of(2026, 11, 12), null);

    assertThat(rows).singleElement().satisfies(row -> {
      assertThat(row.componentSide()).isEqualTo("RH");
      assertThat(row.shift()).isEqualTo(2);
      assertThat(row.completionTime()).isEqualTo(completionTime);
      assertThat(row.finalStatus()).isEqualTo(1);
    });
  }
}
