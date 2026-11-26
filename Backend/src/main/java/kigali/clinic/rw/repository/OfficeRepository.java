package kigali.clinic.rw.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import kigali.clinic.rw.domain.Office;

@Repository
public interface OfficeRepository extends JpaRepository<Office, UUID> {

    Optional<Office> findByOfficeNumber(int officeNumber);
    List<Office> findByName(String name);

    @Query("SELECT o FROM Office o LEFT JOIN Doctor d ON d.office = o WHERE d.id IS NULL ORDER BY o.officeNumber ASC")
    List<Office> findAvailableOffices();
}
