package com.carelink.donation.api.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.carelink.donation.api.enums.DonationStatus;
import com.carelink.donation.api.enums.DonationType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Donation {

    
    public Donation(){}

    
    @Id
    @GeneratedValue( strategy= GenerationType.UUID) //gera id automaticamente
    private String id;

    @Column(nullable=false) //não aceita nulo
    private String donorName;
    @Column(name="donation_value")
    private BigDecimal value;

    @Enumerated(EnumType.STRING)
    private DonationType type;
    @Enumerated(EnumType.STRING)
    private DonationStatus status;
    private LocalDate date;

    //construtor
    public Donation(String id, String donorName, BigDecimal value, DonationType type, DonationStatus status, LocalDate date){
        this.id = id;
        this.donorName = donorName;
        this.value = value;
        this.type = type;
        this.status = status;
        this.date = date;
    }
    
    //getters
    public String getId(){return this.id;}
    public String getDonorName(){return this.donorName;}
    public BigDecimal getValue(){return this.value;}
    public DonationType getType(){return this.type;}
    public DonationStatus getStatus(){return this.status;}
    public LocalDate getDate(){return this.date;}

    //setter 
    public void setId(String id){ this.id=id;}
    public void setDonorName(String donorName){this.donorName = donorName;}
    public void setValue(BigDecimal value){this.value=value;}
    public void setType(DonationType type){this.type = type;}
    public void setStatus(DonationStatus status ){this.status=status;}
    public void setDate(LocalDate date){this.date = date;}
}
