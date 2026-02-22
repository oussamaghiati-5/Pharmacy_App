# Pharmacy Finder & Inventory Platform

This project is a web application designed to make it easier for people in Morocco to find nearby pharmacies, check whether a medicine is available, and help pharmacy staff manage their stock. The goal is to simplify access to essential medicines while providing a clean and modern user experience.

---

## What the application does

Users can search for pharmacies around them, browse medicines, and see availability in real time. Pharmacy staff have access to a dedicated area where they can manage inventory. The application is built with a modern frontend and a Java backend that is being actively developed.

---

## Technologies used

The frontend is built with Nuxt 3 (Vue 3) and Tailwind CSS, with reusable UI components and centralized state management. The backend is written in Java using Spring Boot and exposes REST APIs. External services such as maps, search, and an AI chatbot are integrated or planned.

---

## How to run the project

### Frontend

Install dependencies and start the development server:

```bash
npm install
npm run dev
```

The application will be available at [http://localhost:3000](http://localhost:3000)

### Backend

To start the backend, simply run the provided script:

```bash
cd backend-java
./start-backend.sh
```

This script takes care of building and launching the backend service.

---

## Current status

At the moment, the frontend uses mock data, but the structure is ready to connect directly to the Java backend APIs. The project is still evolving, with authentication, real-time updates, and deployment planned for future versions.

---

## License

MIT
