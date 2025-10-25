package com.wesovilabs.festify.services;

import com.wesovilabs.festify.dto.request.ArtistRequest;
import com.wesovilabs.festify.dto.response.ArtistResumeResponse;
import java.util.List;


public interface ArtistService {

    List<ArtistResumeResponse> listArtists();

    ArtistResumeResponse createArtist(ArtistRequest request);
}
