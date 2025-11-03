package org.test.demojdbc4;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.Instant;

import static java.time.temporal.ChronoUnit.DAYS;

@RestController
@RequestMapping("/api")
class BorrowingController {

    private final BorrowingService borrowingService;

    BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }

    @GetMapping("get")
    public ResponseEntity<String> get() {
        System.out.println(borrowingService
                .findBorrowingsByBorrowDateAfter(Instant.now().minus(30 * 365, DAYS)));
        return ResponseEntity.ok("ok");
    }

}
