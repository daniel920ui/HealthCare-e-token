# TODO - Fix website login/register

## Current status
- [x] Updated REST login session persistence (`/api/public/auth/login`) to force session creation.
- [x] Updated Spring Security form login to redirect to `/` on success and to `/login?error=true` on failure.

## Next steps to verify
- [ ] Run app and open `http://localhost:8080/login`
- [ ] Login with seeded admin: `admin / admin12345`
- [ ] Confirm redirect to `/` and that `/api/admin/me` works.
- [ ] Test register page: `POST /api/public/auth/register` works and then login with created user.

## If still failing (collect evidence)
- [ ] Check browser Network tab for `/login` POST response status
- [ ] Check console/network response from `/api/public/auth/register`
- [ ] Check Spring Boot logs for `Invalid credentials` / `User not found` / SQL errors

