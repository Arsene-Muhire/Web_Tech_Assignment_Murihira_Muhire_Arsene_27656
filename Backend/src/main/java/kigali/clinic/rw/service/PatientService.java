package kigali.clinic.rw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kigali.clinic.rw.domain.AppointmentStatus;
import kigali.clinic.rw.domain.Patient;
import kigali.clinic.rw.repository.AppointmentRepository;
import kigali.clinic.rw.repository.DoctorRepository;
import kigali.clinic.rw.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private AppointmentRepository appointmentRepo;

    public String savePatient(Patient patient) {
        patientRepo.save(patient);
        return "Patient saved successfully";
    }

    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    public Optional<Patient> getPatientById(UUID id) {
        return patientRepo.findById(id);
    }

    public List<Patient> getPatientsByLastName(String lastName) {
        return patientRepo.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

    public Optional<List<Patient>> getPatientsByDoctor(UUID doctorId) {
        if (doctorRepo.findById(doctorId).isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(patientRepo.findByDoctorId(doctorId));
    }

    public List<Patient> getFrequentPatients(Long min) {
        return patientRepo.findFrequentPatients(min);
    }

    public Optional<List<?>> getUpcomingAppointments(String ssNumber) {
        Optional<Patient> patientOpt = patientRepo.findBySsNumber(ssNumber);
        if (patientOpt.isEmpty()) {
            return Optional.empty();
        }
        List<AppointmentStatus> statuses = List.of(AppointmentStatus.SCHEDULED, AppointmentStatus.CONFIRMED);
        return Optional.of(appointmentRepo.findByPatientIdAndAppointmentDateGreaterThanEqualAndStatusInOrderByAppointmentDateAsc(
                patientOpt.get().getId(),
                LocalDate.now(),
                statuses));
    }

    public String updatePatient(UUID id, Patient updated) {
        Optional<Patient> existing = patientRepo.findById(id);
        if (existing.isEmpty()) {
            return "Patient not found";
        }
        Patient patient = existing.get();
        patient.setFirstName(updated.getFirstName());
        patient.setLastName(updated.getLastName());
        patient.setSsNumber(updated.getSsNumber());
        patient.setDateOfBirth(updated.getDateOfBirth());
        patientRepo.save(patient);
        return "Patient updated successfully";
    }

    public String deletePatient(UUID id) {
        if (patientRepo.findById(id).isEmpty()) {
            return "Patient not found";
        }
        patientRepo.deleteById(id);
        return "Patient deleted successfully";
    }
}
