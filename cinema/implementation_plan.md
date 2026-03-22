# Frontend Redesign — Cinéma App (Bootstrap 5 + Thymeleaf)

Upgrade the visual presentation of the app with a modern, cinema-themed Bootstrap 5 interface. All backend code, controllers, entities, services, repositories, routes, and Thymeleaf data bindings remain untouched.

## Proposed Changes

### Shared Fragment (Navbar + Footer)

#### [NEW] [fragments/layout.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/fragments/layout.html)

A reusable Thymeleaf fragment file containing:
- `th:fragment="navbar"`: Dark-themed responsive navbar with Bootstrap 5, brand logo (🎬), and links to Films / Séances / Billets.
- `th:fragment="footer"`: Simple centered footer with copyright text.

---

### Home Page

#### [MODIFY] [index.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/index.html)

- Cinematic dark hero section with gradient background and title
- 3 feature cards with Bootstrap Icons: Films (🎥), Séances (🕒), Billets (🎟️)
- Each card links to the corresponding module using the **exact same** `th:href` as before
- Navbar and footer included via `th:replace`

---

### Films Module

#### [MODIFY] [films/list.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/films/list.html)

- Bootstrap 5 responsive table with striped/hover classes
- `th:each="film : ${films}"` preserved
- All `th:text="${film.xxx}"` preserved
- Edit button: `btn btn-warning btn-sm`
- Delete button: `btn btn-danger btn-sm`
- "Ajouter" CTA at top: `btn btn-primary`

#### [MODIFY] [films/form.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/films/form.html)

- Bootstrap card wrapping the form
- `th:action`, `th:object="${film}"`, `th:field="*{id}"`, `th:field="*{titre}"`, `th:field="*{genre}"`, `th:field="*{dureeMin}"` all preserved
- `form-control` classes on inputs
- Error spans styled with `text-danger`

---

### Séances Module

#### [MODIFY] [seances/list.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/seances/list.html)

- Bootstrap 5 table
- `th:each="seance : ${seances}"` preserved
- All `th:text="${seance.xxx}"` preserved including `seance.film.titre`

#### [MODIFY] [seances/form.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/seances/form.html)

- Bootstrap card form
- `th:field="*{dateHeure}"`, `*{salle}"`, `*{version}"`, `*{film}"` all preserved
- `th:each="film : ${films}"` in select preserved

---

### Billets Module

#### [MODIFY] [billets/list.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/billets/list.html)

- Bootstrap 5 table
- `th:each="billet : ${billets}"` preserved
- All `th:text` on `billet.prix`, `billet.statut`, `billet.dateAchat`, `billet.seance.id` preserved
- Statut badge styled with `badge bg-success` / `badge bg-danger`

#### [MODIFY] [billets/form.html](file:///c:/Users/client1/OneDrive/Bureau/S5.2025.2026/JEE_projets/cinema/src/main/resources/templates/billets/form.html)

- Bootstrap card form
- `th:field="*{prix}"`, `*{statut}"`, `*{dateAchat}"` preserved
- `select name="seance"` with `th:each="seance : ${seances}"` preserved

---

## Design System

| Token | Value |
|-------|-------|
| Primary color | `#e50914` (Netflix red) |
| Dark bg | `#141414` |
| Card bg | `#1e1e2e` |
| Font | Google Fonts `Inter` |
| Framework | Bootstrap 5.3 CDN + Bootstrap Icons 1.11 CDN |

No local static files — all assets via CDN.

## Verification Plan

### Manual Verification

1. **Start the app**: Run `mvn spring-boot:run` in the project directory
2. **Home page**: Visit `http://localhost:8080/` — should show hero section with 3 module cards
3. **Films list**: Visit `http://localhost:8080/films` — Bootstrap table should display, Ajouter button visible
4. **Films form (add)**: Click "Ajouter un film" — form card should open with 3 fields
5. **Films form (edit)**: Click "Modifier" on any film — same form should pre-fill correctly
6. **Films delete**: Click "Supprimer" — should trigger browser confirmation and work
7. **Séances list**: Visit `http://localhost:8080/seances` — table with film name shown
8. **Séances form**: Add/Edit séance — film dropdown should list all films
9. **Billets list**: Visit `http://localhost:8080/billets` — statut badge colored
10. **Billets form**: Add/Edit billet — séance dropdown should list séances
11. **Responsiveness**: Resize browser to mobile width — navbar should collapse to hamburger menu
