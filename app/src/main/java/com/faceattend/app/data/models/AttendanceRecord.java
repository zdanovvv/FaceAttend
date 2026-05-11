package com.faceattend.app.data.models;

public class AttendanceRecord {
    private String id;
    private String type;
    private String timestamp;
    private String status;

    public AttendanceRecord(String id, String type, String timestamp, String status) {
        this.id = id;
        this.type = type;
        this.timestamp = timestamp;
        this.status = status;
    }

    // Getters
    public String getId() { return id; }
    public String getType() { return type; }
    public String getTimestamp() { return timestamp; }
    public String getStatus() { return status; }
}