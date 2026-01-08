package com.clinic.system.config;

import com.clinic.system.model.*;
import com.clinic.system.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final PenggunaRepository penggunaRepository;
    private final DokterRepository dokterRepository;
    private final PasienRepository pasienRepository;
    private final ObatRepository obatRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        seedUsers();
        seedDoctors();
        seedPatients();
        seedMedicines();
    }

    private void seedUsers() {
        if (penggunaRepository.count() == 0) {
            Pengguna admin = new Pengguna();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            penggunaRepository.save(admin);

            Pengguna staff = new Pengguna();
            staff.setUsername("staff");
            staff.setPassword(passwordEncoder.encode("staff123"));
            staff.setRole("STAFF");
            penggunaRepository.save(staff);

            System.out.println("Users seeded!");
        }
    }

    private void seedDoctors() {
        if (dokterRepository.count() == 0) {
            // Create Doctor 1 and their user account
            Dokter d1 = new Dokter();
            d1.setFirstName("Andi");
            d1.setLastName("Wijaya");
            d1.setSpecialization("Umum");
            d1.setPhoneNumber("081234567890");
            d1.setSchedule("Senin - Jumat (09:00 - 15:00)");
            Dokter savedD1 = dokterRepository.save(d1);

            // Create user account for Dr. Andi
            Pengguna doctorUser1 = new Pengguna();
            doctorUser1.setUsername("dr.andi");
            doctorUser1.setPassword(passwordEncoder.encode("andi123"));
            doctorUser1.setRole("DOCTOR");
            doctorUser1.setAssociatedPersonId(savedD1.getId());
            penggunaRepository.save(doctorUser1);

            // Create Doctor 2 and their user account
            Dokter d2 = new Dokter();
            d2.setFirstName("Ratna");
            d2.setLastName("Kumala");
            d2.setSpecialization("Gigi");
            d2.setPhoneNumber("081987654321");
            d2.setSchedule("Selasa - Sabtu (13:00 - 19:00)");
            Dokter savedD2 = dokterRepository.save(d2);

            // Create user account for Dr. Ratna
            Pengguna doctorUser2 = new Pengguna();
            doctorUser2.setUsername("dr.ratna");
            doctorUser2.setPassword(passwordEncoder.encode("ratna123"));
            doctorUser2.setRole("DOCTOR");
            doctorUser2.setAssociatedPersonId(savedD2.getId());
            penggunaRepository.save(doctorUser2);

            System.out.println("Doctors and their user accounts seeded!");
        }
    }

    private void seedPatients() {
        if (pasienRepository.count() == 0) {
            Pasien p1 = new Pasien();
            p1.setFirstName("Budi");
            p1.setLastName("Santoso");
            p1.setGender("Laki-laki");
            p1.setDateOfBirth(LocalDate.of(1985, 5, 20));
            p1.setPhoneNumber("08567890123");
            p1.setAddress("Jl. Merpati No. 10");
            pasienRepository.save(p1);

            Pasien p2 = new Pasien();
            p2.setFirstName("Siti");
            p2.setLastName("Nurhaliza");
            p2.setGender("Perempuan");
            p2.setDateOfBirth(LocalDate.of(1990, 8, 15));
            p2.setPhoneNumber("08123456789");
            p2.setAddress("Jl. Kenanga No. 5");
            pasienRepository.save(p2);

            System.out.println("Patients seeded!");
        }
    }

    private void seedMedicines() {
        if (obatRepository.count() == 0) {
            Obat m1 = new Obat();
            m1.setName("Paracetamol 500mg");
            m1.setCategory("Tablet");
            m1.setStock(500);
            m1.setPrice(new BigDecimal("5000"));
            m1.setExpiryDate(LocalDate.now().plusYears(2));
            obatRepository.save(m1);

            Obat m2 = new Obat();
            m2.setName("Amoxicillin 500mg");
            m2.setCategory("Tablet");
            m2.setStock(40); // Low stock
            m2.setPrice(new BigDecimal("10000"));
            m2.setExpiryDate(LocalDate.now().plusYears(1));
            obatRepository.save(m2);

            Obat m3 = new Obat();
            m3.setName("Ibuprofen 400mg");
            m3.setCategory("Tablet");
            m3.setStock(20); // Very low stock
            m3.setPrice(new BigDecimal("8000"));
            m3.setExpiryDate(LocalDate.now().plusYears(2));
            obatRepository.save(m3);

            System.out.println("Medicines seeded!");
        }
    }
}
