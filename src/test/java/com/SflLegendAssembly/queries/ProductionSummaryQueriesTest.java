package com.SflLegendAssembly.queries;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class ProductionSummaryQueriesTest {

  @Test
  void productionSummaryUsesTheCorrectSideTableAndReturnsLatestShiftRows() {
    var left = ProductionSummaryQueries.findLatestByDateAndShift(
        "LH", LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 31));
    var right = ProductionSummaryQueries.findLatestByDateAndShift(
        "RH", LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 31));

    assertThat(left.sql())
        .contains("FROM machine50blh")
        .contains("PARTITION BY cycle_start_time::date, shift")
        .contains("ORDER BY cycle_start_time DESC, id DESC")
        .contains("WHERE cycle_start_time >= ? AND cycle_start_time < ?")
        .contains("ok_count, not_ok_count, total_part_count")
        .doesNotContain("machine50brh");
    assertThat(right.sql()).contains("FROM machine50brh").doesNotContain("machine50blh");
    assertThat(left.parameters())
        .containsExactly(
            LocalDate.of(2026, 10, 1).atStartOfDay(),
            LocalDate.of(2026, 11, 1).atStartOfDay());
  }

  @Test
  void unsupportedSidesAreRejectedRatherThanInterpolatedIntoSql() {
    assertThat(ProductionSummaryQueries.supportsSide("LH")).isTrue();
    assertThat(ProductionSummaryQueries.supportsSide("RH")).isTrue();
    assertThat(ProductionSummaryQueries.supportsSide("LH; DROP TABLE machine50alh")).isFalse();
    assertThatIllegalArgumentException()
        .isThrownBy(() -> ProductionSummaryQueries.findLatestByDateAndShift(
            "LH; DROP TABLE machine50alh",
            LocalDate.of(2026, 10, 1),
            LocalDate.of(2026, 10, 31)));
  }
}
