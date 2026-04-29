package com.taskmanager.dto;

import java.util.List;
import java.util.Map;

public class CardDto {
    private String id;
    private String colId;
    private String title;
    private String desc;
    private List<String> labels;
    private String priority;
    private String due;
    private String assignee;
    private String assigneeColor;
    private List<Map<String, Object>> checklist;
    private List<Map<String, Object>> comments;
    private long createdAt;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getColId() {
        return colId;
    }

    public void setColId(String colId) {
        this.colId = colId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public List<String> getLabels() {
        return labels;
    }

    public void setLabels(List<String> labels) {
        this.labels = labels;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getDue() {
        return due;
    }

    public void setDue(String due) {
        this.due = due;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public String getAssigneeColor() {
        return assigneeColor;
    }

    public void setAssigneeColor(String assigneeColor) {
        this.assigneeColor = assigneeColor;
    }

    public List<Map<String, Object>> getChecklist() {
        return checklist;
    }

    public void setChecklist(List<Map<String, Object>> checklist) {
        this.checklist = checklist;
    }

    public List<Map<String, Object>> getComments() {
        return comments;
    }

    public void setComments(List<Map<String, Object>> comments) {
        this.comments = comments;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
}