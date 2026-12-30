package org.videogamestoreapi.service;

import org.springframework.stereotype.Service;
import org.videogamestoreapi.models.Category;
import org.videogamestoreapi.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {
        // get all categories
        return categoryRepository.findAll();
    }

    public Optional<Category> getById(int categoryId)
    {
        // get category by id
        return categoryRepository.findById(categoryId);
    }

    public Category create(Category category)
    {
        // create a new category
        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {
        // update category and return the updated category
        Optional<Category> updatedCategory = categoryRepository.findById(categoryId);

        if(updatedCategory.isEmpty()){
            return null;
        }

        Category categoryToUpdate = updatedCategory.get();

        if(category.getCategoryId() != null) categoryToUpdate.setCategoryId(category.getCategoryId());
        if(category.getName() != null) categoryToUpdate.setName(category.getName());
        if(category.getDescription() != null) categoryToUpdate.setDescription(category.getDescription());

        categoryRepository.save(categoryToUpdate);
        return categoryToUpdate;
    }

    public boolean delete(int categoryId)
    {
        // delete category
        Optional<Category> categoryToDelete = categoryRepository.findById(categoryId);
        if(categoryToDelete.isPresent()){
            categoryRepository.delete(categoryToDelete.get());
            return true;
        }
        return false;
    }
}
