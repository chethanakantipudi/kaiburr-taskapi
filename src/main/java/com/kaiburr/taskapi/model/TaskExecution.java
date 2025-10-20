package com.kaiburr.taskapi.model;

import java.util.Date;

public class TaskExecution {
    private String executionId;
    private Date startTime;
    private Date endTime;
    private String output;
    private String status; // "Success" or "Fail"

    // Getter and Setter for executionId
    public String getExecutionId() {
        return executionId;
    }
    public void setExecutionId(String executionId) {
        this.executionId = executionId;
    }

    // Getter and Setter for startTime
    public Date getStartTime() {
        return startTime;
    }
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    // Getter and Setter for endTime
    public Date getEndTime() {
        return endTime;
    }
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    // Getter and Setter for output
    public String getOutput() {
        return output;
    }
    public void setOutput(String output) {
        this.output = output;
    }

    // Getter and Setter for status
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
