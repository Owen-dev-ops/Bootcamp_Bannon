package org.videogamestoreapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.videogamestoreapi.models.Profile;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Integer>
{
}
