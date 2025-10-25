package com.wesovilabs.festify.dto.response;
import java.util.List;

public record ArtistResumeResponse(String id, String name, List<String> genres, Integer listeners) {
}
