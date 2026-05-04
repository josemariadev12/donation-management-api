package com.carelink.donation.api.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.carelink.donation.api.entity.Donation;
import com.carelink.donation.api.enums.DonationType;

@Repository
public interface DonationRepository extends JpaRepository<Donation,String>{
    List<Donation> findByType(DonationType type);
}
