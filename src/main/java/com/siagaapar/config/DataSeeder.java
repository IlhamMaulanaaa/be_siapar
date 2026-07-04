package com.siagaapar.config;

import com.siagaapar.model.Building;
import com.siagaapar.repository.BuildingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final BuildingRepository buildingRepository;

    public DataSeeder(BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository;
    }

    @Override
    public void run(String... args) {
        if (buildingRepository.count() > 0) return;

        Building[] buildings = {
            new Building("Gedung H", "Jl. Imam Bonjol No. 207, Semarang (Fakultas Ilmu Komputer)", -6.9829, 110.4088),
            new Building("Gedung G", "Jl. Imam Bonjol No. 207, Semarang (Fakultas Ilmu Budaya)", -6.9826, 110.4092),
            new Building("Gedung C", "Jl. Imam Bonjol No. 207, Semarang (Fakultas Ekonomi & Bisnis)", -6.9823, 110.4085),
            new Building("Gedung D", "Jl. Imam Bonjol No. 207, Semarang (Fakultas Kesehatan)", -6.9822, 110.4090),
            new Building("Gedung E", "Jl. Imam Bonjol No. 207, Semarang (TVKU, Dinus Tech)", -6.9819, 110.4094),
            new Building("Masjid Baitul Ilmi", "Jl. Imam Bonjol No. 207, Semarang", -6.9831, 110.4082),
            new Building("Gedung A", "Jl. Nakula I No. 5-11, Semarang (Perpustakaan, Biro)", -6.9809, 110.4084),
            new Building("Gedung B", "Jl. Nakula I No. 5-11, Semarang (Fakultas Teknik)", -6.9811, 110.4078),
            new Building("Gedung F", "Jl. Nakula I No. 5-11, Semarang (UKM)", -6.9814, 110.4081),
            new Building("Masjid Baitul Muttaqin", "Jl. Nakula I No. 5-11, Semarang", -6.9806, 110.4076)
        };

        for (Building b : buildings) {
            buildingRepository.save(b);
        }
    }
}
