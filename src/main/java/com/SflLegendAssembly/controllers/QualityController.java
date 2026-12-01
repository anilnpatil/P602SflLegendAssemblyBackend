package com.SflLegendAssembly.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.SflLegendAssembly.dtos.LoadDisplacementGraph;
import com.SflLegendAssembly.queries.QualityQueries;
import com.SflLegendAssembly.services.QualityService;

@RestController
@RequestMapping("/api/quality")
public class QualityController {

  private final QualityService qualityService;

  public QualityController(QualityService qualityService) {
    this.qualityService = qualityService;
  }

  @GetMapping("/load-displacement")
  public LoadDisplacementGraph getLoadDisplacementGraph(
      @RequestParam String machineCode,
      @RequestParam String barcode) {
    if (!QualityQueries.supportsMachine(machineCode)) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported quality machine.");
    }
    String normalizedBarcode = barcode.trim();
    if (normalizedBarcode.isEmpty() || normalizedBarcode.length() > 25) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A valid barcode is required.");
    }
    return qualityService.findLoadDisplacement(machineCode, normalizedBarcode)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "No matching part was found for this machine and barcode."));
  }
}
