package com.project.service;

import com.project.entity.Purchase;
import com.project.repository.PurchaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    public void save(Purchase purchase) {
        purchaseRepository.save(purchase);
    }

    public List<Purchase> getUserPurchases(String email) {
        return purchaseRepository.findByUserEmail(email);
    }
}
