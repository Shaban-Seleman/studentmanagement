package com.example.studentmanagement.model;

import java.time.LocalDateTime;

public class BillingResponse {
    private Long studentId;
    private String studentName;
    private String studentType;
    private Long courseId;
    private String courseTitle;
    private double baseFee;
    private String strategyApplied;
    private double discountAmount;
    private double surchargeAmount;
    private double finalFee;
    private LocalDateTime calculatedAt;

    public BillingResponse() {
        this.calculatedAt = LocalDateTime.now();
    }

    public BillingResponse(Long studentId, String studentName, String studentType,
                          Long courseId, String courseTitle, double baseFee,
                          String strategyApplied, double discountAmount,
                          double surchargeAmount, double finalFee) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentType = studentType;
        this.courseId = courseId;
        this.courseTitle = courseTitle;
        this.baseFee = baseFee;
        this.strategyApplied = strategyApplied;
        this.discountAmount = discountAmount;
        this.surchargeAmount = surchargeAmount;
        this.finalFee = finalFee;
        this.calculatedAt = LocalDateTime.now();
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentType() {
        return studentType;
    }

    public void setStudentType(String studentType) {
        this.studentType = studentType;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        this.baseFee = baseFee;
    }

    public String getStrategyApplied() {
        return strategyApplied;
    }

    public void setStrategyApplied(String strategyApplied) {
        this.strategyApplied = strategyApplied;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public double getSurchargeAmount() {
        return surchargeAmount;
    }

    public void setSurchargeAmount(double surchargeAmount) {
        this.surchargeAmount = surchargeAmount;
    }

    public double getFinalFee() {
        return finalFee;
    }

    public void setFinalFee(double finalFee) {
        this.finalFee = finalFee;
    }

    public LocalDateTime getCalculatedAt() {
        return calculatedAt;
    }

    public void setCalculatedAt(LocalDateTime calculatedAt) {
        this.calculatedAt = calculatedAt;
    }
}
