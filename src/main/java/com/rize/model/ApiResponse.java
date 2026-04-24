package com.rize.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse {
    public String regNo;
    public String setId;
    public int pollIndex;
    public List<Event> events;
}