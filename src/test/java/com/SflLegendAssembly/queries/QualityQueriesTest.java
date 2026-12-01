package com.SflLegendAssembly.queries;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.Test;

class QualityQueriesTest {

  @Test
  void onlySupportsLoadDisplacementGraphFor30BAnd40B() {
    assertThat(QualityQueries.supportsMachine("30B")).isTrue();
    assertThat(QualityQueries.supportsMachine("40B")).isTrue();
    assertThat(QualityQueries.supportsMachine("30A-LH")).isFalse();
    assertThat(QualityQueries.supportsMachine("machine30b; DROP TABLE machine30b")).isFalse();

    assertThat(QualityQueries.findLoadDisplacementByBarcode("30B"))
        .contains("FROM machine30b")
        .contains("mini_load AS min_load, max_load")
        .contains("min_displacement, max_displacement")
        .contains("actual_load, actual_displacement")
        .contains("actual_load1, actual_displacement1")
        .contains("actual_load5, actual_displacement5")
        .contains("WHERE barcode = ?")
        .contains("ORDER BY cycle_start_time DESC, id DESC")
        .contains("LIMIT 1");
    assertThat(QualityQueries.findLoadDisplacementByBarcode("40B"))
        .contains("FROM machine40b");
    assertThatIllegalArgumentException()
        .isThrownBy(() -> QualityQueries.findLoadDisplacementByBarcode("30A-LH"));
  }
}
