package com.carelink.donation.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.carelink.donation.api.dto.DonationRequestDTO;
import com.carelink.donation.api.dto.DonationResponseDTO;
import com.carelink.donation.api.enums.DonationStatus;
import com.carelink.donation.api.enums.DonationType;
import com.carelink.donation.api.service.DonationService;

import jakarta.validation.Valid;

@RestController
public class DonationController {
    private final DonationService donationService;

    public DonationController(DonationService donationService){
        this.donationService=donationService;
    }

    @PostMapping("/api/doacoes")
    public ResponseEntity<DonationResponseDTO> create(@RequestBody @Valid DonationRequestDTO dto){
        DonationResponseDTO response = donationService.create(dto);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/api/doacoes")
    public ResponseEntity<List<DonationResponseDTO>> showAll(@RequestParam(required= false) DonationType type){
        if(type != null) return ResponseEntity.ok(donationService.findbyType(type));
        return ResponseEntity.ok(donationService.findAll());
    }

    @GetMapping("/api/doacoes/{id}")
    public ResponseEntity<DonationResponseDTO> findById(@PathVariable String id){
       
        return ResponseEntity.ok(donationService.findById(id));
    }

    @PutMapping("/api/doacoes/{id}/status")
    public ResponseEntity<DonationResponseDTO> updateStatus(@PathVariable String id,@RequestParam DonationStatus status){
        return ResponseEntity.ok(donationService.updateStatus(id, status));
    }

    @DeleteMapping("/api/doacoes/{id}")
    public ResponseEntity<DonationResponseDTO> delete(@PathVariable String id){
        donationService.delete(id);
        return ResponseEntity.noContent().build();
    }


    
}
