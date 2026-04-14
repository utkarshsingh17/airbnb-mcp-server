package com.utkarsh.airbnb_mcp_server.domain;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

public record Property(
        @JsonPropertyDescription("Unique identifier of the property.") String id,
        @JsonPropertyDescription("Street address of the property.") String address,
        @JsonPropertyDescription("Number of bedrooms in the property.") int numberBedrooms,
        @JsonPropertyDescription("Number of bathrooms in the property.") int numberBathrooms,
        @JsonPropertyDescription("Maximum number of guests supported.") int capacity,
        @JsonPropertyDescription("Available amenities in the property.") List<String> amenitiesList,
        @JsonPropertyDescription("Rent per night in USD.") double rentPerNight
) {
}
