package com.SflLegendAssembly.services;

import java.util.Optional;

import com.SflLegendAssembly.dtos.LoadDisplacementGraph;

public interface QualityService {
  Optional<LoadDisplacementGraph> findLoadDisplacement(String machineCode, String barcode);
}
