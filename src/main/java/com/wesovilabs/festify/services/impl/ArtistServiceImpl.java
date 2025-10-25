package com.wesovilabs.festify.services.impl;

import com.wesovilabs.festify.dto.request.ArtistRequest;
import com.wesovilabs.festify.dto.response.ArtistResumeResponse;
import com.wesovilabs.festify.mapper.ArtistMapper;
import com.wesovilabs.festify.persistence.jpa.ArtistJpaRepository;
import com.wesovilabs.festify.persistence.jpa.entity.ArtistEntity;
import com.wesovilabs.festify.services.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistServiceImpl implements ArtistService {

    final private ArtistJpaRepository artistJpaRepository;
    final private ArtistMapper artistMapper;

    @Autowired
    public ArtistServiceImpl(ArtistJpaRepository artistJpaRepository, ArtistMapper artistMapper) {
        this.artistJpaRepository = artistJpaRepository;
        this.artistMapper = artistMapper;
    }


    @Override
    public List<ArtistResumeResponse> listArtists() {
       List <ArtistEntity> artist = this.artistJpaRepository.findAll();

       return artist.stream().map(ArtistMapper::mArtistResumeResponse).toList();
    }

 @Override
    public ArtistResumeResponse createArtist(ArtistRequest request) {
        
        ArtistEntity newArtist = artistMapper.toEntity(request); 
        ArtistEntity savedArtist = artistJpaRepository.save(newArtist); 
        return artistMapper.toResumeResponse(savedArtist); 
    }
}


