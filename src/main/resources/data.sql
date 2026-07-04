-- ============================================================
-- Seed data untuk gedung Udinus (Universitas Dian Nuswantoro)
-- Semarang, Jawa Tengah
-- 
-- Cara menjalankan:
--   mysql -u root siaga_apar < data.sql
-- ============================================================

TRUNCATE TABLE buildings;

INSERT INTO buildings (name, address, latitude, longitude, created_at, updated_at) VALUES
('Gedung H', 'Jl. Imam Bonjol No. 207, Semarang (Fakultas Ilmu Komputer)', -6.9829, 110.4088, NOW(), NOW()),
('Gedung G', 'Jl. Imam Bonjol No. 207, Semarang (Fakultas Ilmu Budaya)', -6.9826, 110.4092, NOW(), NOW()),
('Gedung C', 'Jl. Imam Bonjol No. 207, Semarang (Fakultas Ekonomi & Bisnis)', -6.9823, 110.4085, NOW(), NOW()),
('Gedung D', 'Jl. Imam Bonjol No. 207, Semarang (Fakultas Kesehatan)', -6.9822, 110.4090, NOW(), NOW()),
('Gedung E', 'Jl. Imam Bonjol No. 207, Semarang (TVKU, Dinus Tech)', -6.9819, 110.4094, NOW(), NOW()),
('Masjid Baitul Ilmi', 'Jl. Imam Bonjol No. 207, Semarang', -6.9831, 110.4082, NOW(), NOW()),
('Gedung A', 'Jl. Nakula I No. 5-11, Semarang (Perpustakaan, Biro)', -6.9809, 110.4084, NOW(), NOW()),
('Gedung B', 'Jl. Nakula I No. 5-11, Semarang (Fakultas Teknik)', -6.9811, 110.4078, NOW(), NOW()),
('Gedung F', 'Jl. Nakula I No. 5-11, Semarang (UKM)', -6.9814, 110.4081, NOW(), NOW()),
('Masjid Baitul Muttaqin', 'Jl. Nakula I No. 5-11, Semarang', -6.9806, 110.4076, NOW(), NOW());
