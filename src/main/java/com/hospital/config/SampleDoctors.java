package com.hospital.config;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import com.hospital.entity.Doctor;
import com.hospital.repository.DoctorRepository;

// On startup: add a doctor for each department on the
// website, so every specialty can be booked.
// Doctors already in the database (same email) are skipped.
// Turn off with SAMPLE_DOCTORS=false
@Component
@ConditionalOnProperty(name = "app.sample-doctors",
        havingValue = "true", matchIfMissing = true)
public class SampleDoctors implements ApplicationRunner {

    private static final Logger log =
            LoggerFactory.getLogger(SampleDoctors.class);

    private final DoctorRepository doctorRepository;

    public SampleDoctors(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        int added = 0;
        for (Doctor doctor : doctors()) {
            if (doctorRepository.existsByEmail(doctor.getEmail())
                    || doctorRepository.existsByPhone(doctor.getPhone())) {
                continue;
            }
            doctorRepository.save(doctor);
            added++;
        }
        if (added > 0) {
            log.info("Added {} sample doctors", added);
        }
    }

    private static List<Doctor> doctors() {
        return List.of(
            doctor("Dr. Emily Carter", "Cardiology", "emily.carter",
                    "4045550101", "MD, FACC", 14, 180, "Heart Care"),
            doctor("Dr. Arjun Mehta", "Neurology", "arjun.mehta",
                    "4045550102", "MD, DM Neurology", 12, 200, "Brain & Spine"),
            doctor("Dr. Laura Chen", "Neurology", "laura.chen",
                    "4045550103", "MD, PhD", 8, 170, "Brain & Spine"),
            doctor("Dr. Michael Brooks", "Orthopedics", "michael.brooks",
                    "4045550104", "MS Ortho", 16, 160, "Bone & Joint"),
            doctor("Dr. Priya Nair", "Orthopedics", "priya.nair",
                    "4045550105", "MS Ortho, Sports Medicine", 7, 140, "Bone & Joint"),
            doctor("Dr. Sofia Alvarez", "Pediatrics", "sofia.alvarez",
                    "4045550106", "MD Pediatrics", 11, 120, "Child Health"),
            doctor("Dr. Hannah Lee", "Gynecology", "hannah.lee",
                    "4045550107", "MD, FACOG", 13, 150, "Women's Health"),
            doctor("Dr. Daniel Kim", "Dermatology", "daniel.kim",
                    "4045550108", "MD Dermatology", 9, 130, "Skin Care"),
            doctor("Dr. Robert Hayes", "Oncology", "robert.hayes",
                    "4045550109", "MD, Medical Oncology", 18, 220, "Cancer Centre"),
            doctor("Dr. Ananya Rao", "ENT", "ananya.rao",
                    "4045550110", "MS ENT", 10, 110, "Ear, Nose & Throat"),
            doctor("Dr. James Walker", "Ophthalmology", "james.walker",
                    "4045550111", "MD Ophthalmology", 15, 140, "Eye Care"),
            doctor("Dr. Maria Gonzalez", "General Medicine", "maria.gonzalez",
                    "4045550112", "MBBS, MD", 20, 90, "Internal Medicine"),
            doctor("Dr. Kevin Patel", "General Medicine", "kevin.patel",
                    "4045550113", "MBBS", 5, 80, "Internal Medicine"),
            doctor("Dr. Olivia Turner", "Emergency", "olivia.turner",
                    "4045550114", "MD Emergency Medicine", 12, 100, "Emergency & Trauma"),
            doctor("Dr. Samuel Owens", "Radiology", "samuel.owens",
                    "4045550115", "MD Radiology", 14, 120, "Imaging"));
    }

    private static Doctor doctor(
            String name, String specialization, String emailName,
            String phone, String qualification, int experienceYears,
            double consultationFee, String department) {
        Doctor doctor = new Doctor();
        doctor.setName(name);
        doctor.setSpecialization(specialization);
        doctor.setEmail(emailName + "@carepoint.com");
        doctor.setPhone(phone);
        doctor.setQualification(qualification);
        doctor.setExperienceYears(experienceYears);
        doctor.setConsultationFee(consultationFee);
        doctor.setDepartment(department);
        doctor.setAvailable(true);
        return doctor;
    }
}
