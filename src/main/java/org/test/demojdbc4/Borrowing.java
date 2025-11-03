package org.test.demojdbc4;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table(name = "borrowing")
public class Borrowing {
    @Id
    private UUID id;

    private UUID requestedBookId;

    private Instant borrowDate;

    private Instant returnDate;

    private String status;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getRequestedBookId() {
        return requestedBookId;
    }

    public void setRequestedBookId(UUID requestedBookId) {
        this.requestedBookId = requestedBookId;
    }

    public Instant getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Instant borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Instant getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Instant returnDate) {
        this.returnDate = returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Borrowing{" +
                "id=" + id +
                ", requestedBookId=" + requestedBookId +
                ", borrowDate=" + borrowDate +
                ", returnDate=" + returnDate +
                ", status='" + status + '\'' +
                '}';
    }
}