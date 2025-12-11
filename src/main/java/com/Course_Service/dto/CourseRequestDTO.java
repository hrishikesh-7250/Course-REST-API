package com.Course_Service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public class CourseRequestDTO {

    @NotBlank(message = "Code is mandatory")
    private String code;


    @NotBlank(message = "Title is mandatory")
    private String title;


    private String description;


    @Min(1)
    private Integer durationHours;


    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal fee;

    public CourseRequestDTO() {
    }

    public CourseRequestDTO(String code, String title, String description, Integer durationHours, BigDecimal fee) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.durationHours = durationHours;
        this.fee = fee;
    }

    public @NotBlank(message = "Code is mandatory") String getCode() {
        return code;
    }

    public void setCode(@NotBlank(message = "Code is mandatory") String code) {
        this.code = code;
    }

    public @NotBlank(message = "Title is mandatory") String getTitle() {
        return title;
    }

    public void setTitle(@NotBlank(message = "Title is mandatory") String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public @Min(1) Integer getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(@Min(1) Integer durationHours) {
        this.durationHours = durationHours;
    }

    public @DecimalMin(value = "0.0", inclusive = false) BigDecimal getFee() {
        return fee;
    }

    public void setFee(@DecimalMin(value = "0.0", inclusive = false) BigDecimal fee) {
        this.fee = fee;
    }
}
