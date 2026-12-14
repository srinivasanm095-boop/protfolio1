# Full-Stack Developer Portfolio

## Architecture
React (Vite) -> Axios -> Spring Boot (controller -> service -> repository) -> MySQL
Admin APIs use HTTP Basic auth with BCrypt-hashed passwords. Use HTTPS in production.

Folders: `frontend/portfolio-ui` (React), `backend/portfolio-api` (Spring Boot), `database/schema.sql`.

## Run locally (Java 17+, Maven, Node 20+, MySQL 8)
1. Database: open `database/schema.sql` in MySQL Workbench and run it.
2. Backend:
       cd backend/portfolio-api
       export DB_PASSWORD=your_mysql_password ADMIN_PASSWORD=choose_a_strong_one
       mvn spring-boot:run
   Windows PowerShell: `$env:DB_PASSWORD="..."; $env:ADMIN_PASSWORD="..."`
   (IntelliJ: add both under Run configuration > Environment variables.)
3. Frontend:
       cd frontend/portfolio-ui
       npm install
       npm run dev
   Site: http://localhost:5173 , admin: http://localhost:5173/admin (user `admin`).

## Test in Postman (base http://localhost:8080)
| Method | Path | Auth |
|---|---|---|
| GET | /api/projects, /api/projects/{id}, /api/skills, /api/education | none |
| POST | /api/contact | none |
| POST/PUT/DELETE | /api/projects, /api/skills, /api/education (+ /{id}) | Basic |
| GET/DELETE | /api/contact, /api/contact/{id} | Basic |

Contact body: `{"name":"A","email":"a@b.com","subject":"Hi","message":"Hello"}`

## Deploy
1. Managed MySQL: create a database and run `schema.sql` against it (skip CREATE DATABASE, change USE).
2. Render: new Web Service, Docker, root `backend/portfolio-api`. Set `DB_URL` (jdbc:mysql://HOST:PORT/DB?sslMode=REQUIRED),
   `DB_USERNAME`, `DB_PASSWORD`, `ADMIN_USERNAME`, `ADMIN_PASSWORD`, `FRONTEND_URL` (no trailing slash).
3. Vercel/Netlify: root `frontend/portfolio-ui`, build `npm run build`, output `dist`,
   variable `VITE_API_URL=https://your-api.onrender.com/api`.

## Customise
- Name, email, links, photo: `src/pages/profile.js` (hero and About text: `Home.jsx`).
- Resume: replace `public/resume.pdf`.
- Project screenshots: put them in `public/` and enter `/file.png` as imageUrl in the admin dashboard.

## Git
    git init && git add . && git commit -m "Portfolio" 
