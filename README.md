# ☕ Káva Bez Hraníc – Full-stack Java E-shop

Kompletná webová aplikácia e-shopu s výberovou kávou postavená v **Java Spring Boot**, prepojená s **MySQL** a zabezpečená cez **Spring Security**.

## 🚀 Hlavné funkcie
- **Zákaznícka časť:** Katalóg produktov, filtrovanie kategórií, nákupný košík v `HttpSession` (s úpravou množstva) a spracovanie objednávok (`@Transactional`) s automatickým odpočtom zo skladu.
- **Admin sekcia (`/admin/sklad`):** Chránená rolou `ADMIN` (predvolené `admin` / `kava123`), umožňuje správu skladu, pridávanie nových produktov a prehľad prijatých objednávok.
- **REST API (`/api`):** Verejné JSON endpointy (`/api/produkty`, `/api/produkty/{id}`, `/api/kategorie`) pripravené pre napojenie externého frontendu.
- **Automatické testy:** Jednotkové testy biznis logiky (`CartServiceTest`, `OrderServiceTest`) napísané v **JUnit 5** a **Mockito**.

## 🛠️ Technológie
- **Backend:** Java 17, Spring Boot, Spring Data JPA (Hibernate), Spring Security, REST API
- **Databáza:** MySQL
- **Frontend:** Thymeleaf, Bootstrap 5, HTML5, CSS3
- **Testovanie a nástroje:** JUnit 5, Mockito, Maven, Git / GitHub

## ⚙️ Rýchle spustenie
1. Vytvor databázu `kavabezhranic` v MySQL a uprav prihlasovacie údaje v `src/main/resources/application.properties`.
2. Spusti aplikáciu cez triedu `KavaBezHranicApplication`.
3. E-shop otvor na `http://localhost:8080/`, administráciu na `http://localhost:8080/admin/sklad` a REST API na `http://localhost:8080/api/produkty`.
