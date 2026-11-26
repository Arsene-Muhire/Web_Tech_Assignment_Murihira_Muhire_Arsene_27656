package kigali.clinic.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.repository.OfficeRepository;

@Service
public class OfficeService {

    @Autowired
    private OfficeRepository officeRepo;

    public String saveOffice(Office office) {
        if (officeRepo.findByOfficeNumber(office.getOfficeNumber()).isPresent()) {
            return "Office number already exists";
        }
        officeRepo.save(office);
        return "Office saved successfully";
    }

    public List<Office> getAllOffices() {
        return officeRepo.findAll();
    }

    public Optional<Office> getOfficeById(UUID id) {
        return officeRepo.findById(id);
    }

    public List<Office> getAvailableOffices() {
        return officeRepo.findAvailableOffices();
    }

    public String updateOffice(UUID id, Office updatedOffice) {
        Optional<Office> existing = officeRepo.findById(id);
        if (existing.isEmpty()) {
            return "Office not found";
        }
        Office office = existing.get();
        office.setName(updatedOffice.getName());
        office.setOfficeNumber(updatedOffice.getOfficeNumber());
        officeRepo.save(office);
        return "Office updated successfully";
    }

    public String deleteOffice(UUID id) {
        if (officeRepo.findById(id).isEmpty()) {
            return "Office not found";
        }
        officeRepo.deleteById(id);
        return "Office deleted successfully";
    }
}
