package com.SflLegendAssembly.services.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.SflLegendAssembly.dtos.LoadDisplacementGraph;
import com.SflLegendAssembly.dtos.LoadDisplacementGraph.Point;
import com.SflLegendAssembly.queries.QualityQueries;
import com.SflLegendAssembly.services.QualityService;

@Service
public class QualityServiceImpl implements QualityService {

  private final JdbcTemplate jdbcTemplate;

  public QualityServiceImpl(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  @Override
  public Optional<LoadDisplacementGraph> findLoadDisplacement(String machineCode, String barcode) {
    return jdbcTemplate.query(
        QualityQueries.findLoadDisplacementByBarcode(machineCode),
        resultSet -> resultSet.next()
            ? Optional.of(mapGraph(resultSet, machineCode))
            : Optional.empty(),
        barcode);
  }

  private static LoadDisplacementGraph mapGraph(ResultSet resultSet, String machineCode)
      throws SQLException {
    List<Point> points = List.of(
        point(resultSet, 0),
        point(resultSet, 1),
        point(resultSet, 2),
        point(resultSet, 3),
        point(resultSet, 4),
        point(resultSet, 5));
    return new LoadDisplacementGraph(
        machineCode,
        resultSet.getString("barcode"),
        resultSet.getObject("cycle_start_time", java.time.LocalDateTime.class),
        resultSet.getObject("min_load", Float.class),
        resultSet.getObject("max_load", Float.class),
        resultSet.getObject("min_displacement", Float.class),
        resultSet.getObject("max_displacement", Float.class),
        points);
  }

  private static Point point(ResultSet resultSet, int number) throws SQLException {
    String suffix = number == 0 ? "" : Integer.toString(number);
    return new Point(
        number,
        resultSet.getObject("actual_load" + suffix, Float.class),
        resultSet.getObject("actual_displacement" + suffix, Float.class));
  }
}
