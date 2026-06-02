package com.hospital.dto;

public class MetaData {

    private int totalRecords;
    private int currentPage;

    public MetaData() {
    }

    public MetaData(int totalRecords, int currentPage) {
        this.totalRecords = totalRecords;
        this.currentPage = currentPage;
    }

    public int getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(int totalRecords) {
        this.totalRecords = totalRecords;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }
}