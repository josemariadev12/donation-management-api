package com.carelink.donation.api.dto;

import java.math.BigDecimal;

import com.carelink.donation.api.enums.DonationType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class DonationRequestDTO {

    @NotBlank(message="nome obrigatório")
    private String donorName;
    @NotNull(message="Deve ser obrigatório")
    @Positive(message="valor não pode ser negativo")
    private BigDecimal value;
    @NotNull(message="Tipo é obrigatório")
    private DonationType type;
    
    //getters
    public String getDonorName(){ return donorName;}
    public BigDecimal getValue(){ return value;}
    public DonationType getType(){ return type;}

    //setter
    public void setDonorName(String donorName){ this.donorName=donorName;}
    public void setValue( BigDecimal value ){ this.value=value;}
    public void setType(DonationType type){ this.type = type;}

}
