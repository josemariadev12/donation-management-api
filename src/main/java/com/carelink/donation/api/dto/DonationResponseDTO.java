package com.carelink.donation.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carelink.donation.api.enums.DonationStatus;
import com.carelink.donation.api.enums.DonationType;



public class DonationResponseDTO {
   

    private String id;
    private String donorName;
    private BigDecimal value;
    private DonationType type;
    private DonationStatus status;
    private LocalDate date;

    public DonationResponseDTO() {}

    public DonationResponseDTO(String id, String donorName, BigDecimal value, DonationType type, DonationStatus status, LocalDate date) {
        this.id = id;
        this.donorName = donorName;
        this.value = value;
        this.type = type;
        this.status = status;
        this.date = date;
    }


    public String getId(){return id;}
    public String getDonorName(){return donorName;}
    public BigDecimal getValue(){return value;}
    public DonationType getType(){return type;}
    public DonationStatus getStatus(){return status;}
    public LocalDate getDate(){return date;}

    public void setId(String id){this.id=id;}
    public void setDonorName(String donorName){this.donorName=donorName;}
    public void setValue(BigDecimal value){this.value=value;}
    public void setType(DonationType type){this.type=type;}
    public void setStatus(DonationStatus status){this.status=status;}
    public void setDate(LocalDate date){this.date=date;}
}
