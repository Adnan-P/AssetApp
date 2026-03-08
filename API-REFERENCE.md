# Asset Tracking API Reference

Base URL: `http://localhost:8080`

Asset endpoints require authentication. After **login**, use the same session (cookie) for asset requests. Examples below use a cookie jar file `cookies.txt` to persist the session.

---

## 1. Authentication

### Register (create user)

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"myuser\",\"password\":\"mypass\"}"
```

### Login

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"username\":\"myuser\",\"password\":\"mypass\"}" \
  -c cookies.txt
```

Use `-c cookies.txt` to save the session cookie. Use `-b cookies.txt` in the following requests to stay logged in.

### Logout

```bash
curl -X POST http://localhost:8080/auth/logout \
  -b cookies.txt
```

---

## 2. Assets (all require login; use `-b cookies.txt`)

### Create asset

```bash
curl -X POST http://localhost:8080/assets \
  -H "Content-Type: application/json" \
  -b cookies.txt \
  -d "{\"name\":\"Laptop\",\"description\":\"Company laptop\",\"serialNumber\":\"SN001\",\"category\":\"IT\"}"
```

Minimal body (only `name` required):

```bash
curl -X POST http://localhost:8080/assets \
  -H "Content-Type: application/json" \
  -b cookies.txt \
  -d "{\"name\":\"Monitor\"}"
```

### Get all assets

```bash
curl -X GET "http://localhost:8080/assets" \
  -b cookies.txt
```

### Get all assets (search by name)

```bash
curl -X GET "http://localhost:8080/assets?search=laptop" \
  -b cookies.txt
```

### Get asset by ID

```bash
curl -X GET http://localhost:8080/assets/1 \
  -b cookies.txt
```

### Update asset (PATCH, partial update)

```bash
curl -X PATCH http://localhost:8080/assets/1 \
  -H "Content-Type: application/json" \
  -b cookies.txt \
  -d "{\"name\":\"Laptop Pro\",\"category\":\"Hardware\"}"
```

Send only fields you want to change. Example: only description:

```bash
curl -X PATCH http://localhost:8080/assets/1 \
  -H "Content-Type: application/json" \
  -b cookies.txt \
  -d "{\"description\":\"Updated description\"}"
```

### Soft delete asset

```bash
curl -X DELETE http://localhost:8080/assets/1 \
  -b cookies.txt
```

Returns 204 No Content on success. The asset is soft-deleted and no longer appears in list or search.

---

## Quick test flow (copy-paste)

```bash
# 1. Register
curl -X POST http://localhost:8080/auth/register -H "Content-Type: application/json" -d "{\"username\":\"test\",\"password\":\"test123\"}"

# 2. Login (saves session to cookies.txt)
curl -X POST http://localhost:8080/auth/login -H "Content-Type: application/json" -d "{\"username\":\"test\",\"password\":\"test123\"}" -c cookies.txt

# 3. Create asset
curl -X POST http://localhost:8080/assets -H "Content-Type: application/json" -b cookies.txt -d "{\"name\":\"Laptop\",\"serialNumber\":\"SN001\"}"

# 4. Get all assets
curl -X GET "http://localhost:8080/assets" -b cookies.txt

# 5. Get asset by ID (use id from step 3 response, e.g. 1)
curl -X GET http://localhost:8080/assets/1 -b cookies.txt

# 6. Update asset
curl -X PATCH http://localhost:8080/assets/1 -H "Content-Type: application/json" -b cookies.txt -d "{\"description\":\"Updated\"}"

# 7. Delete asset (soft)
curl -X DELETE http://localhost:8080/assets/1 -b cookies.txt

# 8. Logout
curl -X POST http://localhost:8080/auth/logout -b cookies.txt
```
