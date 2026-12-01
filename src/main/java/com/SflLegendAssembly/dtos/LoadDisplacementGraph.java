package com.SflLegendAssembly.dtos;

import java.time.LocalDateTime;
import java.util.List;

public record LoadDisplacementGraph(
    String machineCode,
    String barcode,
    LocalDateTime cycleStartTime,
    Float minLoad,
    Float maxLoad,
    Float minDisplacement,
    Float maxDisplacement,
    List<Point> points) {

  public record Point(int number, Float load, Float displacement) {
  }
}
