package com.challenge.car.infrastructure.adapter.input.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

@Schema(name = "SearchRequest", description = "Payload to initiate a car search")
public record SearchRequestDTO(

        @Schema(description = "Unique identifier of the car", example = "1234aBc", requiredMode = Schema.RequiredMode.REQUIRED)
        @JsonProperty("carId")
        @NotBlank String carId,

        @Schema(description = "Check-in date in dd/MM/yyyy format", example = "29/12/2023", type = "string", pattern = "dd/MM/yyyy")
        @JsonFormat(pattern = "dd/MM/yyyy")
        @JsonProperty("checkIn")
        @NotNull LocalDate checkIn,

        @Schema(description = "Check-out date in dd/MM/yyyy format", example = "31/12/2023", type = "string", pattern = "dd/MM/yyyy")
        @JsonFormat(pattern = "dd/MM/yyyy")
        @JsonProperty("checkOut")
        @NotNull LocalDate checkOut,

        @Schema(description = "List of guest ages", example = "[30, 29, 1, 3]", requiredMode = Schema.RequiredMode.REQUIRED)
        @JsonProperty("ages")
        @NotEmpty List<Integer> ages
) {
    public SearchRequestDTO {
        if (checkIn != null && checkOut != null && !checkIn.isBefore(checkOut)) {
            throw new IllegalArgumentException("CheckIn must be before CheckOut");
        }
        if (ages != null) {
            ages = List.copyOf(ages);
        }
    }
}