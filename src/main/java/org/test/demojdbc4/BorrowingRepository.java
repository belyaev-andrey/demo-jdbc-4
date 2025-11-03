package org.test.demojdbc4;

import org.springframework.data.repository.ListCrudRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

interface BorrowingRepository extends ListCrudRepository<Borrowing, UUID> {

    List<Borrowing> findBorrowingsByBorrowDateAfter(Instant borrowDateAfter);

}
