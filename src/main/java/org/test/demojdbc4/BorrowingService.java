package org.test.demojdbc4;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
class BorrowingService {

    private final BorrowingRepository borrowingRepository;

    BorrowingService(BorrowingRepository borrowingRepository) {
        this.borrowingRepository = borrowingRepository;
    }

    @Transactional
    public List<Borrowing> findBorrowingsByBorrowDateAfter(Instant minus) {
        return borrowingRepository.findBorrowingsByBorrowDateAfter(minus);
    }
}
