# HapifyMe Automation Framework

Acest proiect reprezintă un framework de testare automatizată dezvoltat pentru platforma **HapifyMe**. Scopul proiectului este asigurarea calității și stabilității fluxurilor principale de utilizator (Autentificare, Postare pe Feed și Editare Profil) prin teste de regresie automatizate.

---

## 🚀 Tehnologii Utilizate

Proiectul este construit folosind cele mai bune practici din industrie, bazându-se pe următoarea stivă tehnologică:
* **Limbaj de programare:** Java 23 (OpenJDK)
* **Framework de BDD:** Cucumber JVM (v7.14.0) – permite scrierea scenariilor în format Gherkin (limbaj natural)
* **Framework de Automatizare UI:** Selenide – un wrapper inteligent peste Selenium WebDriver care oferă gestionare automată a browserului, elemente AJAX stabile și Smart Waits încorporate
* **Arhitectură:** Page Object Model (POM) – pentru o separare clară între logica paginilor UI și pașii de test
* **Gestionare dependențe:** Maven

---

## 📋 Scenarii de Test Implementate

Framework-ul acoperă următoarele funcționalități critice:

1. **Login Functionality (`Login.feature`)**
    * Testare de tip *Data-Driven* (Scenario Outline) utilizând seturi diferite de date (cazuri pozitive și negative) pentru verificarea comportamentului paginii de autentificare.
2. **Post Management (`Post.feature`)**
    * Validarea fluxului de creare a unei noi postări pe feed-ul utilizatorului și verificarea apariției acesteia în mod dinamic.
3. **Profile Management (`Profile.feature`)**
    * Editarea informațiilor de cont (modificarea numelui de profil din setări) prin trimiterea parametrilor structurați sub formă de `DataTable`.

---
<img width="1603" height="842" alt="raport-cucumber" src="https://github.com/user-attachments/assets/e7cb93b4-a943-4779-af80-0a0c4f67bdc5" />
