# Digital Marketing Frontend

A modern React frontend for the Digital Marketing application.

## Features

- User Authentication (Login/Logout)
- User Registration
- Role-based Dashboard (Admin/Customer)
- Protected Routes
- Modern UI with responsive design

## Setup

1. Install dependencies:
```bash
npm install
```

2. Start the development server:
```bash
npm run dev
```

The app will run on `http://localhost:3000`

## Backend Configuration

Make sure your Spring Boot backend is running on `http://localhost:8080`. The API base URL is configured in `src/services/api.js`.

## API Endpoints

- `POST /api/auth/login` - User login
- `POST /api/users/register` - User registration

## Technologies

- React 18
- React Router DOM 6
- Axios for API calls
- Vite for build tooling
- CSS3 for styling



