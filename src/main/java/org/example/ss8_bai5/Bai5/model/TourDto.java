package org.example.ss8_bai5.bai5.model;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.example.ss8_bai5.bai5.validation.ValidDateRange;
import org.example.ss8_bai5.bai5.validation.ValidPrice;
import org.example.ss8_bai5.bai5.validation.ValidTourCode;


import java.time.LocalDate;

@ValidPrice
@ValidDateRange
public class TourDto {
    @NotBlank
    @ValidTourCode
    private String tourCode;

    @Positive
    private double adultPrice;

    @Positive
    private double childPrice;

    @FutureOrPresent
    private LocalDate startDate;

    private LocalDate endDate;


    public TourDto() {
    }

    public TourDto(String tourCode, double adultPrice, double childPrice, LocalDate startDate, LocalDate endDate) {
        this.tourCode = tourCode;
        this.adultPrice = adultPrice;
        this.childPrice = childPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public double getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(double adultPrice) {
        this.adultPrice = adultPrice;
    }

    public double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(double childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}