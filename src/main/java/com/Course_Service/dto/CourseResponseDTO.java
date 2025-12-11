package com.Course_Service.dto;

import java.math.BigDecimal;

public class CourseResponseDTO {

    private Long id;
    private String code;
    private String title;
    private String description;
    private Integer durationHours;
    private BigDecimal fee;

    public CourseResponseDTO() {
    }

    public CourseResponseDTO(Long id, String code, String title, String description, Integer durationHours, BigDecimal fee) {
        this.id = id;
        this.code = code;
        this.title = title;
        this.description = description;
        this.durationHours = durationHours;
        this.fee = fee;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(Integer durationHours) {
        this.durationHours = durationHours;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }
}
