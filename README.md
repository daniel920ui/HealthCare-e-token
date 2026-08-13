# Healthcare E-Token System

A full-stack digital OPD Queue & Appointment Management platform built with **Java Spring Boot** and **Bootstrap 5**.

## Features
- **Patient Portal**: Book OPD tokens, view real-time queue position, download PDF pass with QR code
- **Doctor Room Control**: Call next patient, mark consultations complete, manage daily queue
- **Admin Dashboard**: Department & Doctor management, system stats, token audit log
- **Live TV Queue Display**: Full-screen waiting room display with auto-refresh
- **QR Code & PDF Pass**: ZXing QR code + OpenPDF token pass generation

## Tech Stack
- **Backend**: Java 17, Spring Boot 3.3, Spring Data JPA, Spring Security (BCrypt + RBAC)
- **Database**: H2 In-Memory (default) / MySQL (configurable)
- **Frontend**: HTML5, CSS3, JavaScript, Bootstrap 5, Font Awesome 6
- **Libraries**: ZXing (QR Code), OpenPDF (PDF Generation)

## Quick Start
```bash
mvn spring-boot:run
```
Open [http://localhost:8080](http://localhost:8080)

## Demo Accounts
| Role    | Email                   | Password     |
|---------|-------------------------|--------------|
| Admin   | admin@hospital.com      | admin12345   |
| Doctor  | dr.smith@hospital.com   | doctor12345  |
| Patient | patient@hospital.com    | patient12345 |

## Deployment
This app includes a `Dockerfile` for container deployment on Render, Railway, or any Docker host.
