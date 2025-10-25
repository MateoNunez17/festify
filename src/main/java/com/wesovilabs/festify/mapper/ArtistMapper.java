package com.wesovilabs.festify.mapper;

import org.springframework.stereotype.Component;
import com.wesovilabs.festify.dto.request.ArtistRequest;
import com.wesovilabs.festify.dto.response.ArtistResumeResponse;
import com.wesovilabs.festify.persistence.jpa.entity.ArtistEntity;

@Component
public class ArtistMapper {

public ArtistEntity toEntity(ArtistRequest request) { 
        ArtistEntity entity = new ArtistEntity();
        
        entity.setName(request.name()); 
        entity.setGenres(request.genres());
        entity.setCountry(request.country());
        entity.setListeners(0.0);
        entity.setStatus("ACTIVE"); 
        
        return entity;
    }

    public static ArtistResumeResponse mArtistResumeResponse(ArtistEntity artistEntity) {
        return new  ArtistResumeResponse
                ("ID-00"+artistEntity.getId(),
                        artistEntity.getName(),
                        artistEntity.getGenres(),
                        artistEntity.getListeners().intValue());

    }


    public static ArtistResumeResponse toResumeResponse(ArtistEntity savedArtist) {
        throw new UnsupportedOperationException("Unimplemented method 'toResumeResponse'");
    }



}
