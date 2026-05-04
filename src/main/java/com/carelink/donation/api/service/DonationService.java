package com.carelink.donation.api.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.carelink.donation.api.dto.DonationRequestDTO;
import com.carelink.donation.api.dto.DonationResponseDTO;
import com.carelink.donation.api.entity.Donation;
import com.carelink.donation.api.enums.DonationStatus;
import com.carelink.donation.api.enums.DonationType;
import com.carelink.donation.api.repository.DonationRepository;

@Service
public class DonationService {

    private final DonationRepository repository;

  

    public DonationService(DonationRepository repository){
        this.repository = repository;
    }
    
    public DonationResponseDTO create(DonationRequestDTO dto){
        
        if(dto.getValue().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }

        //dto->entity
        Donation donation = new Donation();
        donation.setDonorName(dto.getDonorName());
        donation.setType(dto.getType());
        donation.setValue(dto.getValue());
        donation.setStatus(DonationStatus.PENDING);
        donation.setDate(LocalDate.now());

        Donation saved = repository.save(donation);

        return new DonationResponseDTO(saved.getId(),saved.getDonorName(),saved.getValue(),saved.getType(),saved.getStatus(),saved.getDate());

    }

    public DonationResponseDTO findById(String id){
        Donation donation = repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Doação não encontrada"));
        return new DonationResponseDTO(
            donation.getId(), 
            donation.getDonorName(),
            donation.getValue(),
            donation.getType(),
            donation.getStatus(),
            donation.getDate());

    }

    public List<DonationResponseDTO> findAll(){
        return repository.findAll()
               .stream()
               .map(donation -> new DonationResponseDTO(
                    donation.getId(),
                    donation.getDonorName(),
                    donation.getValue(),
                    donation.getType(),
                    donation.getStatus(),
                    donation.getDate()
                ))
                .toList();
    }

    public DonationResponseDTO updateStatus(String id, DonationStatus status){
        Donation donation = repository.findById(id)
        .orElseThrow(()-> new IllegalArgumentException("Doação não encontrada"));

        if(donation.getStatus() == DonationStatus.RECEIVED){
            throw new IllegalArgumentException("Status finalizado!");
        }

        donation.setStatus(status);
        Donation update = repository.save(donation);
        return new DonationResponseDTO(
            update.getId(),
            update.getDonorName(),
            update.getValue(),
            update.getType(),
            update.getStatus(),
            update.getDate()
        );
    }
    public void delete(String id){
        Donation donation = repository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Doação não encontrada"));

        if(donation.getStatus() == DonationStatus.RECEIVED){
          throw new IllegalArgumentException("Doação Enviada");
        }
        repository.delete(donation);
    }
    public List<DonationResponseDTO> findbyType(DonationType type){
        return repository.findByType(type)
               .stream()
               .map(donation -> new DonationResponseDTO(
                donation.getId(),
                donation.getDonorName(),
                donation.getValue(),
                donation.getType(),
                donation.getStatus(),
                donation.getDate()
                ))
                .toList();

    }
}
