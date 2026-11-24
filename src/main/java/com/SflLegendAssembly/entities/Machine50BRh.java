package com.SflLegendAssembly.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@Entity 
@Table(name = "machine50brh")
public class Machine50BRh {
  @Id 
  @GeneratedValue (strategy = GenerationType.IDENTITY)
  private Long id;
  @Column (name = "barcode", length = 25, unique = true, nullable = false)
  private String barcode;
  @Column (name = "operator_name", length = 16)
  private String operatorName;
  private Integer shift;
  @Column (name = "cycle_start_time")
  private LocalDateTime cycleStartTime;
  @Column (name = "hole_1_status")  
  private Integer hole1Status;
  @Column (name = "hole_2_status")  
  private Integer hole2Status;
  @Column (name = "hole_3_status")  
  private Integer hole3Status;
  @Column (name = "hole_4_status")  
  private Integer hole4Status;
  @Column (name = "hole_5_status")  
  private Integer hole5Status;
  @Column (name = "hole_6_status")  
  private Integer hole6Status;
  @Column (name = "hole_7_status")  
  private Integer hole7Status;
  @Column (name = "hole_8_status")  
  private Integer hole8Status;  
  @Column (name = "final_status")
  private Integer finalStatus;
  @Column(name = "ok_count")
  private Integer okCount;
  @Column(name = "not_ok_count")
  private Integer notOkCount;
  @Column(name = "total_part_count")
  private Integer totalPartCount;
  @Column(name = "cycle_time")
  private Integer cycleTime;
  @Column(name = "cycle_end_time")
  private LocalDateTime cycleEndTime;  
}
