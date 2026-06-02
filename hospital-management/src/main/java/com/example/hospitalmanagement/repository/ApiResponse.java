package com.hospital.dto;

public class ApiResponse<T> {

    private String status;
    private int code;
    private T data;
    private MetaData meta;

    public ApiResponse() {
    }

    public ApiResponse(
            String status,
            int code,
            T data,
            MetaData meta) {

        this.status = status;
        this.code = code;
        this.data = data;
        this.meta = meta;
    }

    public String getStatus() {
        return status;
    }

    public int getCode() {
        return code;
    }

    public T getData() {
        return data;
    }

    public MetaData getMeta() {
        return meta;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setMeta(MetaData meta) {
        this.meta = meta;
    }
}