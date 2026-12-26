package org.videogamestoreapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.videogamestoreapi.models.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer>
{
}
