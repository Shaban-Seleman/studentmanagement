package com.example.studentmanagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.model.BillingResponse;
import com.example.studentmanagement.service.BillingService;

@RestController
@RequestMapping("/billing")
public class BillingController {
    private final BillingService billingService;

    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    /**
     * Calculate billing for a student enrolling in a course
     * Example: GET /billing/1/1
     */
    @GetMapping("/{studentId}/{courseId}")
    public BillingResponse calculateBilling(@PathVariable Long studentId, 
                                           @PathVariable Long courseId) {
        return billingService.calculateBilling(studentId, courseId);
    }
}
