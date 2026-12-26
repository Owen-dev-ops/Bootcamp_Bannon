package org.videogamestoreapi.service;

import org.springframework.stereotype.Service;
import org.videogamestoreapi.models.Profile;
import org.videogamestoreapi.repository.ProfileRepository;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }
}
