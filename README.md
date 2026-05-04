# Event Manager Spring — Cultural Events API

Aplikacja webowa REST API do zarządzania wydarzeniami kulturalnymi, zbudowana w Spring Boot.

## Opis projektu

System umożliwia przeglądanie, filtrowanie i zarządzanie wydarzeniami kulturalnymi takimi jak koncerty, spektakle i wystawy. Użytkownicy mogą rejestrować się na wybrane wydarzenia, a organizatorzy mogą dodawać nowe i zarządzać ich szczegółami.

## Encje

- **Wydarzenie** — tytuł, opis, data, lokalizacja, typ, organizator, lista uczestników
- **Organizator** — imię, nazwisko, email, lista organizowanych wydarzeń
- **Uczestnik** — imię, nazwisko, email, lista zapisanych wydarzeń
- **TypWydarzenia** — nazwa typu (np. koncert, wystawa, spektakl), lista wydarzeń

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- H2 (baza danych in-memory)
- Lombok
- Maven

## Funkcjonalności

-  Paginowane przeglądanie wydarzeń, organizatorów i uczestników
-  Filtrowanie wydarzeń po typie, lokalizacji i dacie
-  Grupowanie wydarzeń według typu
-  Wyszukiwanie najbliższego wydarzenia
-  Wyszukiwanie organizatora z największą liczbą wydarzeń
-  Wyszukiwanie uczestnika zapisanego na najwięcej wydarzeń
-  Rejestracja uczestnika na wydarzenie
-  Trzy formy dependency injection (konstruktor, setter, @Autowired)

##  Uruchomienie

```bash
git clone https://github.com/wiki05ww/event-manager-spring.git
cd event-manager-spring
./mvnw spring-boot:run
```

Aplikacja dostępna pod: `http://localhost:8080`  
Konsola H2: `http://localhost:8080/h2-console`

## Przykładowe endpointy

| Metoda | Endpoint | Opis |
|--------|----------|------|
| GET | `/api/wydarzenia` | Lista wydarzeń (paginacja) |
| GET | `/api/wydarzenia/filtruj/typ?typ=koncert` | Filtrowanie po typie |
| GET | `/api/wydarzenia/filtruj/lokalizacja?lokalizacja=Warszawa` | Filtrowanie po lokalizacji |
| GET | `/api/wydarzenia/filtruj/data?data=2025-06-01` | Filtrowanie po dacie |
| GET | `/api/wydarzenia/najblizsze` | Najbliższe wydarzenie |
| GET | `/api/wydarzenia/grupuj` | Grupowanie po typie |
| POST | `/api/wydarzenia` | Dodanie nowego wydarzenia |
| GET | `/api/organizatorzy` | Lista organizatorów (paginacja) |
| GET | `/api/uczestnicy` | Lista uczestników (paginacja) |
| POST | `/api/uczestnicy/{id}/zapisz/{wydarzenieId}` | Rejestracja na wydarzenie |

## Struktura projektu

```
src/main/java/com/kulturapp/kulturapp/
├── controller/       # Kontrolery REST
├── model/            # Encje JPA
├── repository/       # Repozytoria Spring Data
├── service/          # Logika biznesowa
└── DataInitializer   # Dane testowe
```
