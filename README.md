# ☕ Káva Bez Hraníc – Full-stack Java E-shop

Kompletná webová aplikácia e-shopu s výberovou kávou postavená v **Java Spring Boot**, prepojená s **MySQL** a zabezpečená cez **Spring Security**.

## 🚀 Hlavné funkcie
- **Zákaznícka časť:** Katalóg produktov, filtrovanie kategórií, nákupný košík v `HttpSession` a spracovanie objednávok (`@Transactional`) s automatickým odpočtom zo skladu.
- **Admin sekcia (`/admin/sklad`):** Chránená rolou `ADMIN` (predvolené `admin` / `kava123`), umožňuje správu skladu, pridávanie produktov, prehľad objednávok a počiatočné naskladnenie cez `CommandLineRunner`.

## 🛠️ Technológie
- **Backend:** Java 17, Spring Boot, Spring Data JPA (Hibernate), Spring Security
- **Databáza:** MySQL
- **Frontend:** Thymeleaf, Bootstrap 5, HTML5, CSS3
- **Nástroje:** Maven, Git / GitHub

## ⚙️ Rýchle spustenie
1. Vytvor databázu `kavabezhranic` v MySQL a uprav prihlasovacie údaje v `src/main/resources/application.properties`.
2. Spusti aplikáciu cez triedu `KavaBezHranicApplication`.
3. E-shop otvor na `http://localhost:8080/` a administráciu na `http://localhost:8080/admin/sklad`.
