package uz.pdp.repository;





import uz.pdp.model.Author;

import java.util.List;
import java.util.Optional;

import uz.pdp.repository.base.CrudRepository;

public interface AuthorRepository extends CrudRepository<Author, String> {
}