package uz.pdp.repository.inMem;

import org.springframework.stereotype.Repository;
import uz.pdp.model.Borrow;
import uz.pdp.repository.BorrowRepository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class BorrowRepositoryInMem implements BorrowRepository {

    private final List<Borrow> BORROWS = new CopyOnWriteArrayList<>();

    @Override
    public List<Borrow> findAll() {
        return List.of();
    }

    @Override
    public Optional<Borrow> findById(String id) {
        return Optional.empty();
    }

    @Override
    public Borrow save(Borrow borrow) {
        return null;
    }

    @Override
    public void delete(Borrow borrow) {

    }
}
