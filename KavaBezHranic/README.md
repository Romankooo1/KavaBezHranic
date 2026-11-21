# ☕ Káva Bez Hraníc – E-shop s výberovou kávou

Full-stack webová aplikácia e-shopu postavená v **Java Spring Boot** s prepojením na relačnú databázu **MySQL**.

## 🚀 Funkcionalita
- **Katalóg produktov:** Prehľadné zobrazenie zrnkovej kávy, kávovarov a príslušenstva s informáciou o cene a dostupnosti na sklade.
- **Filtrovanie podľa kategórií:** Dynamické filtrovanie ponuky priamo z databázy.
- **Nákupný košík (`HttpSession`):** Pridávanie produktov do košíka, automatické sčítavanie rovnakých položiek, výpočet medzisúčtu a celkovej sumy k úhrade, odstraňovanie položiek.
- **Automatické naskladnenie (`CommandLineRunner`):** Počiatočné naplnenie kategórií a produktov pri prvom spustení prázdnej databázy.

## 🛠️ Použité technológie
- **Backend:** Java 17, Spring Boot 3, Spring Web, Spring Data JPA (Hibernate)
- **Databáza:** MySQL
- **Frontend:** Thymeleaf, HTML5, Bootstrap 5
- **Nástroje:** Maven, IntelliJ IDEA, Git / GitHub

## ⚙️ Spustenie projektu lokálne
1. Vytvor prázdnu databázu `kavabezhranic` v MySQL (alebo nechaj aplikáciu, nech si ju vytvorí automaticky).
2. V súbore `src/main/resources/application.properties` nastav svoje prihlasovacie údaje (`spring.datasource.username` a `spring.datasource.password`).
3. Spusti triedu `KavaBezHranicApplication`.
4. Otvor prehliadač na adrese `http://localhost:8080/`.