package com.SflLegendAssembly.queries;

import java.util.Map;

public final class QualityQueries {

  private static final Map<String, String> MACHINE_TABLES = Map.of(
      "30B", "machine30b",
      "40B", "machine40b");

  private QualityQueries() {
  }

  public static boolean supportsMachine(String machineCode) {
    return MACHINE_TABLES.containsKey(machineCode);
  }

  public static String findLoadDisplacementByBarcode(String machineCode) {
    String tableName = MACHINE_TABLES.get(machineCode);
    if (tableName == null) {
      throw new IllegalArgumentException("Unsupported machine code.");
    }

    return """
        SELECT barcode, cycle_start_time,
               mini_load AS min_load, max_load,
               min_displacement, max_displacement,
               actual_load, actual_displacement,
               actual_load1, actual_displacement1,
               actual_load2, actual_displacement2,
               actual_load3, actual_displacement3,
               actual_load4, actual_displacement4,
               actual_load5, actual_displacement5
        FROM %s
        WHERE barcode = ?
        ORDER BY cycle_start_time DESC, id DESC
        LIMIT 1
        """.formatted(tableName);
  }
}
